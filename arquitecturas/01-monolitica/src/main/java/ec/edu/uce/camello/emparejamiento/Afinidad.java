package ec.edu.uce.camello.emparejamiento;

public record Afinidad(int habilidades, int experiencia, int cercania, int gustos) {

    public int total() {
        return habilidades + experiencia + cercania + gustos;
    }
}
