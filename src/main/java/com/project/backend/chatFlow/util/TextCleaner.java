package com.project.backend.chatFlow.util;

public class TextCleaner {

    public static String cleanMarkdown(String text) {
        if (text == null) return "";

        return text
                // Remove Markdown headings and symbols
                .replaceAll("(?m)^#+\\s*", "")    // remove leading # in headings
                .replaceAll("\\*{1,2}", "")       // remove * or **
                .replaceAll("_", "")              // remove underscores
                .replaceAll("`", "")              // remove code markers
                .replaceAll(">\\s*", "")          // remove blockquotes
                .replaceAll("\\n{2,}", "\n")      // collapse multiple newlines
                .trim();
    }
}
