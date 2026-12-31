
package com.codereview.aicodereview.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.tools.Diagnostic;
import javax.tools.DiagnosticCollector;
import javax.tools.JavaCompiler;
import javax.tools.JavaFileObject;
import javax.tools.ToolProvider;

import org.springframework.stereotype.Service;

@Service
public class JavaCompilerService {

    private static final Pattern PUBLIC_TYPE_PATTERN = Pattern.compile(
            "\\bpublic\\s+(?:(?:abstract|final|strictfp)\\s+)*"
            + "(?:class|interface|enum|record)\\s+"
            + "([A-Za-z_$][A-Za-z0-9_$]*)"
    );

    public String compileCode(String sourceCode) {

        if (sourceCode == null || sourceCode.isBlank()) {
            return "No source code provided.";
        }

        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();

        if (compiler == null) {
            return "Java compiler not available. "
                    + "Please use a JDK image instead of a JRE image.";
        }

        DiagnosticCollector<JavaFileObject> diagnostics =
                new DiagnosticCollector<>();

        Path tempDirectory = null;

        try {
            tempDirectory = Files.createTempDirectory("code-review-");

            String className = findPublicClassName(sourceCode);

            Path sourceFile = tempDirectory.resolve(className + ".java");

            Files.writeString(sourceFile, sourceCode);

            StringBuilder report = new StringBuilder();

            try (var fileManager = compiler.getStandardFileManager(
                    diagnostics, Locale.getDefault(), null)) {

                Iterable<? extends JavaFileObject> files =
                        fileManager.getJavaFileObjects(sourceFile.toFile());

                boolean success = compiler.getTask(
                        null,
                        fileManager,
                        diagnostics,
                        List.of(
                                "-d", tempDirectory.toString(),
                                "--release", "21"
                        ),
                        null,
                        files
                ).call();

                report.append("JAVA COMPILATION REPORT\n");
                report.append("=======================\n\n");

                report.append("Source file: ")
                        .append(className)
                        .append(".java\n\n");

                if (success) {
                    report.append("Compilation successful.\n");
                } else {
                    report.append("Compilation failed.\n");
                }

                for (Diagnostic<? extends JavaFileObject> diagnostic
                        : diagnostics.getDiagnostics()) {

                    report.append("\nType: ")
                            .append(diagnostic.getKind());

                    report.append("\nLine: ")
                            .append(diagnostic.getLineNumber());

                    report.append("\nMessage: ")
                            .append(diagnostic.getMessage(Locale.getDefault()));

                    report.append("\n");
                }
            }

            return report.toString();

        } catch (IOException exception) {

            return "File handling error: " + exception.getMessage();

        } catch (RuntimeException exception) {

            return "Compilation error: " + exception.getMessage();

        } finally {

            if (tempDirectory != null) {
                deleteTemporaryFiles(tempDirectory);
            }
        }
    }

    private String findPublicClassName(String sourceCode) {

        Matcher matcher = PUBLIC_TYPE_PATTERN.matcher(sourceCode);

        if (matcher.find()) {
            return matcher.group(1);
        }

        return "ReviewCode";
    }

    private void deleteTemporaryFiles(Path directory) {

        try (var paths = Files.walk(directory)) {

            paths.sorted(Comparator.reverseOrder())
                    .forEach(path -> {
                        try {
                            Files.deleteIfExists(path);
                        } catch (IOException exception) {
                            // Temporary file cleanup is best effort.
                        }
                    });

        } catch (IOException exception) {
            // Ignore cleanup errors.
        }
    }
}

