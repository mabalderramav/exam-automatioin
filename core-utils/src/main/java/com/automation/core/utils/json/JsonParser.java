package com.automation.core.utils.json;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.List;

public final class JsonParser {
    private JsonParser() {
        // Default constructor.
    }

    public static <T> String toJsonString(final T object, final Class<T> entityClass) {
        Gson gson = new GsonBuilder().excludeFieldsWithoutExposeAnnotation().setPrettyPrinting().create();
        return gson.toJson(object, entityClass);
    }

    public static <T> String toJsonString(final List<T> objectList, final Class<T> entityClass) {
        Gson gson = new GsonBuilder().excludeFieldsWithoutExposeAnnotation().setPrettyPrinting().create();
        Type type = TypeToken.getParameterized(List.class, entityClass).getType();
        return gson.toJson(objectList, type);
    }

    public static <T> T fromJsonString(final String json, final Class<T> entityClass) {
        Gson gson = new GsonBuilder().excludeFieldsWithoutExposeAnnotation().create();
        return gson.fromJson(json, entityClass);
    }

    public static <T> T fromJsonString(final String json, final Type type) {
        Gson gson = new GsonBuilder().excludeFieldsWithoutExposeAnnotation().create();
        return gson.fromJson(json, type);
    }

    public static <T> List<T> fromJsonStringToList(final String json, final Class<T> entityClass) {
        Gson gson = new GsonBuilder().excludeFieldsWithoutExposeAnnotation().create();
        Type type = TypeToken.getParameterized(List.class, entityClass).getType();
        return gson.fromJson(json, type);
    }
}
