public class Aluno extends Pessoa {
    private String rgm;

    public Aluno() {}

    public String getRgm() {
        return rgm;
    }

    public void setRgm(String rgm) {
        this.rgm = rgm;
    }

    
    public String mostraClasse() {
        return "Aluno";
    }
}