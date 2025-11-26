package recyclerView;

public class Tarefa {

    private int id;
    private String tarefa;

    public Tarefa(int id, String tarefa){
        this.id = id;
        this.tarefa = tarefa;
    }
    public int getId() {
        return id;
    }

    public String getTarefa() {
        return tarefa;
    }
}
