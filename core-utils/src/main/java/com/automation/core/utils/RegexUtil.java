package com.automation.core.utils;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class RegexUtil {
    private RegexUtil(){
    }

    public static String getMatchValue(final String regex, final  String text){
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(text);
        String match = "";
        if (matcher.find()) {
            match = matcher.group();
        }

        return match;
    }

    public static List<String> getMatchValues(final String regex, final  String text){
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(text);
        List<String> matches = new ArrayList<>();
        while (matcher.find()) {
            matches.add(matcher.group());
        }

        return matches;
    }

    public static List<String> getMatchValues(final String regex, final  String text, final int group){
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(text);
        List<String> matches = new ArrayList<>();
        while (matcher.find()) {
            matches.add(matcher.group(group));
        }

        return matches;
    }
}
