package BancoDeDados;

import android.content.ContentValues;

import java.util.List;

public interface ITaskDAO {
    public List<ContentValues> listar();
    public long inserir(ContentValues contValues);
    public void alteraRegistro(int id, String tarefas);
    public void deletarRegistro(int id);
}
