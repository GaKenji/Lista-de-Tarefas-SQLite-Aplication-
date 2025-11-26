package com.example.listworks.Activitys;

import android.app.AlertDialog;
import android.content.ContentValues;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.listworks.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

import BancoDeDados.TaskDAO;
import recyclerView.Tarefa;
import recyclerView.TaskAdapter;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    private FloatingActionButton botao;
    private RecyclerView recyclerView;
    private TaskAdapter adapter;
    private TaskDAO taskDAO;
    private List<Tarefa> listaTarefas = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        taskDAO = new TaskDAO(this); //instancia da TaskDao para manipular o banco de dados

        //Pega o id dos componentes
        recyclerView = findViewById(R.id.recyclerView);
        botao = findViewById(R.id.floatingButton);


        //Criação do adapter
        adapter = new TaskAdapter(listaTarefas);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        botao.setOnClickListener(this);//Seta o click no FloatButton

        //Seta o click longo do adapter
        adapter.setOnTaskLongClickListener((tarefa, position) -> {
            mostrarDialog(tarefa, position);
        });
        //Seta o click curto do adapter
        adapter.setOnTaskClickListener((tarefa, position) -> {
            editarTarefa(tarefa);
        });

        atualizarTarefas();//atualiza a RecyclerView
    }

    protected void onResume(){
        //Garante que quando eu retornar a tela principal, a RecyclerView esteja atualizada
        super.onResume();
        atualizarTarefas();
    }
    
    @Override
    public void onClick(View v) {
        //Navega para a tela de Adição/Edição de tarefas quando eu apertar o FAB
        if(v.getId() == R.id.floatingButton){
            Intent intent = new Intent(this, TasksEditor.class);
            startActivity(intent);
        }
    }
    private void atualizarTarefas(){
        //Puxa as informações do BD Atual para atualizar a RecyclerView
        listaTarefas.clear();
        List<ContentValues> listaContV = taskDAO.listar();

        for(ContentValues c: listaContV){
            int id = c.getAsInteger("id");
            String tarefa = c.getAsString("tarefa");

            listaTarefas.add(new Tarefa(id, tarefa));
        }
        adapter.notifyDataSetChanged();
    }

    private void mostrarDialog(Tarefa tarefa, int position){
        //Cria um AlertDialog para a ação de deletar um item da RecyclerView
        new AlertDialog.Builder(this)
                .setTitle("Excluir Tarefa")
                .setMessage("Deseja realmente excluir esta tarefa?")
                .setPositiveButton("Sim", (dialog, which) -> {
                    excluirTarefa(tarefa, position);
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }
    private void excluirTarefa(Tarefa tarefa, int position) {
        //Exclui a tarefa (o item selecionado na RecyclerView) caso o usuário confirme a ação no AlertDialog;
        TaskDAO taskDao = new TaskDAO(this);
        taskDao.deletarRegistro(tarefa.getId());
        listaTarefas.remove(position);
        adapter.notifyItemRemoved(position);
        Toast.makeText(this, "Tarefa excluída!", Toast.LENGTH_SHORT).show();
    }

    private void editarTarefa(Tarefa tarefa){
        //Leva o usuário para a tela de edição de tarefas caso o unuário de um clique curto no item
        Intent intent = new Intent(this, TasksEditor.class);
        intent.putExtra("id", tarefa.getId());
        intent.putExtra("tarefa", tarefa.getTarefa());
        startActivity(intent);
    }

}