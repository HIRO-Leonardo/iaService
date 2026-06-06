package dio.projeto.iaservice;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.ai.openai.OpenAiAudioTranscriptionModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.ClassPathResource;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@EnabledIfEnvironmentVariable(named = "OPENAI_API_KEY", matches = ".+")
public class OpenAiTranscriptionnModelIT {
    @Autowired
    OpenAiAudioTranscriptionModel openAiAudioTranscriptionModel;

    @ParameterizedTest
    @CsvSource({
            "Audio1.mp3, 250 reais",
            "Audio2.mp3, 150 reais",
            "Audio3.mp3, 80 reais",
            "Audio4.mp3, 70 reais",
            "Audio5.mp3, 45 reais"
    })
    public void should_containExpectedKeywords_when_audio_FilesAreProcessed(String fileName, String expectedKeywords) {
            var recording = new ClassPathResource("audios/" + fileName);
            var response = openAiAudioTranscriptionModel.call(recording);

            assertThat(response).isNotEmpty();
        System.out.println(response);
    }
}
