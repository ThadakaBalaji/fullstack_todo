
package com.todo.service;

import java.util.List;
import com.todo.model.Todo;

public interface TodoService {
    Todo createTodo(Todo todo);
    List<Todo> getAllTodos();
    Todo updateTodo(Long id, Todo todo);
    void deleteTodo(Long id);
}
