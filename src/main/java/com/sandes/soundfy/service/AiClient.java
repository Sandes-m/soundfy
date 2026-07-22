package com.sandes.soundfy.service;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import com.sandes.soundfy.exception.EnvVarNotFoundException;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class AiClient {

    private static final String MODELO_AI = "gemini-3.1-flash-lite";
    private static final String geminiApi = System.getenv("GEMINI_API_KEY");
    public static DateTimeFormatter formatoBr = DateTimeFormatter.ofPattern("dd/MM/uuuu");

    static {
        if (geminiApi == null || geminiApi.isEmpty()) {
            throw new EnvVarNotFoundException("Variável de ambiente (GEMINI_API_KEY) não configurada nesse dispositivo");
        }
    }

    public static String generoMusicalArtista(String artista) {
        Client client = Client.builder()
                .apiKey(geminiApi)
                .build();

        GenerateContentResponse response =
                client.models.generateContent(
                        MODELO_AI,
                        "Devolva o gênero musical do seguinte artista: " + artista + ". " +
                                "Devolva o gênero de maneira simples, por exemplo, pop, rock, funk, etc. EXATAMENTE " +
                                "no formato citado, a resposta deve ser em letras minúsculas, sem acento, hífen, ou espaços. " +
                                "Reforçando com um novo exemplo, se você receber o artista Elvis Presley, seu retorno será" +
                                "rock, se o artista for Michael Jackson, seu retorno, será pop, siga esse padrão para todos. " +
                                "E em caso do artista possuir mais de um gênero musical, traga o mais relevante.",
                        null
                );

        return response.text();
    }

    public static String obterInfoArtista(String artista) {
        Client client = Client.builder()
                .apiKey(geminiApi)
                .build();

        GenerateContentResponse response =
                client.models.generateContent(
                        MODELO_AI,
                        "Devolva a biografia do seguinte artista: " + artista + ". " +
                                "A Biografia deve ser curta sendo limitada a 250 caracteres, e contendo apenas as informações " +
                                "mais relevantes sobre o artista. Lembre-se a biografia não pode de maneira alguma, ultrapassar 250 caracteres. " +
                                "Não adicione introduções, nem explicações, nem marcações em código (como crases ou ```). Apenas entregue a " +
                                "resposta.",
                        null
                );

        return response.text();
    }

    public static String obterFotoArtista(String artista) {
        Client client = Client.builder()
                .apiKey(geminiApi)
                .build();

        GenerateContentResponse response =
                client.models.generateContent(
                        MODELO_AI,
                        "Forneça um link de imagem pública (URL HTTPS direta do gettyimages.com) da foto oficial do seguinte artista: " + artista + ". " +
                                "Sua resposta deve conter EXCLUSIVAMENTE a URL da imagem em texto puro. A URL deve ser curta " +
                                "sendo limitada a 250 caracteres ou menos." +
                                "Não adicione introduções, nem explicações, nem marcações em código (como crases ou ```). " +
                                "Se não encontrar uma URL válida, retorne apenas a palavra N/A.",
                        null
                );

        return response.text();
    }

    public static String pesquisarMusicasArtista(String artista) {
        Client client = Client.builder()
                .apiKey(geminiApi)
                .build();

        GenerateContentResponse response =
                client.models.generateContent(
                        MODELO_AI,
                        "Liste as 30 melhores e mais conhecidas músicas do artista: " + artista + " , devolva em forma de lista " +
                                "com uma música em baixo da outra. Não adicione introduções, nem explicações, nem marcações em código (como crases ou ```). " +
                                "Caso o artista possua menos que 30 músicas em sua carreira, liste todas as disponíveis do mesmo.",
                        null
                );

        return response.text();
    }

    public static String buscaDeMusicas(String musica) {
        Client client = Client.builder()
                .apiKey(geminiApi)
                .build();

        GenerateContentResponse response =
                client.models.generateContent(
                        MODELO_AI,
                        "Liste todas as músicas existentes de nome: " + musica + " , e o nome do artista ao lado (ex: Yesterday - The Beatles). " +
                                "Sua resposta deve ser estritamente um array JSON de strings no formato ['Musica - Artista', 'Musica - Artista']. " +
                                "Não adicione blocos de código com crases (markdown), nem introduções, nem explicações. Retorne apenas o array bruto.",
                        null
                );

        return response.text();
    }

    public static String bucarNomeAlbum(String musica, String artista) {
        Client client = Client.builder()
                .apiKey(geminiApi)
                .build();

        GenerateContentResponse response =
                client.models.generateContent(
                        MODELO_AI,
                        "Forneça o nome do album musical cuja a música: " + musica + " do(a) seguinte artista: " + artista
                                + " faz parte." +
                                "Sua resposta deve conter EXCLUSIVAMENTE o NOME do album musical. " +
                                "Não adicione introduções, nem explicações, nem marcações em código (como crases ou ```). " +
                                "Se não encontrar o nome do album, retorne apenas a palavra N/A. Caso a musica não faça parte de um " +
                                "album, retorne apenas a frase Single Avulso",
                        null
                );

        return response.text();
    }

    public static LocalDate buscarDataLancamento(String musica, String artista) {
        Client client = Client.builder()
                .apiKey(geminiApi)
                .build();

        GenerateContentResponse response =
                client.models.generateContent(
                        MODELO_AI,
                        "Forneça a data de lançamento da música: " + musica + " do(a) seguinte artista: " + artista +
                                ". Sua resposta deve conter EXCLUSIVAMENTE a DATA do lançamento da música no formato DD/MM/YYYY " +
                                "(ex: 18/06/2008)." + " A resposta não pode conter espaços invisíveis." +
                                "Não adicione introduções, nem explicações, nem marcações em código (como crases ou ```). " +
                                "Se não encontrar a data de lançamento, retorne apenas a data como N/A.",
                        null
                );

        String data = Objects.requireNonNull(response.text()).trim();

        try {
            return LocalDate.parse(data, formatoBr);
        } catch (Exception e) {
            return null;
        }
    }

}
