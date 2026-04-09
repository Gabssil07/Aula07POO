public class Professor extends Pessoa {
    private int matricula;
    private String campus;

    public Professor() {}

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public String getCampus() {
        return campus;
    }

    public void setCampus(String campus) {
        this.campus = campus;
    }

    public String mostraClasse() {
        return "Professor";
    }
}