package com.sandes.soundfy.utils;

import java.util.List;

public interface JsonService {

    <T> T obterDados(String json, Class<T> classe);
    <T> List<T> obterLista(String json, Class<T> classe);

}
