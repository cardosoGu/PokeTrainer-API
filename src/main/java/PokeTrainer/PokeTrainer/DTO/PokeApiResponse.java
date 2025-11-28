package PokeTrainer.PokeTrainer.DTO;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
//Class DTO to map the big JSON
public class PokeApiResponse {
    private String name;
    private int height;
    private int weight;
    private List<TypeWrapper> types;

    @Getter
    @Setter
    public static class TypeWrapper {
        private Type type;

        @Getter
        @Setter
        public static class Type {
            private String name;
        }
    }
}
