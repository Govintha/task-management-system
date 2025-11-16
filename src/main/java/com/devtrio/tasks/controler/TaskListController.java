package com.devtrio.tasks.controler;

import com.devtrio.tasks.dto.TaskListDTO;
import com.devtrio.tasks.entity.TaskList;
import com.devtrio.tasks.service.TaskListService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/task-list")
public class TaskListController {

    private final TaskListService taskListService;

    public TaskListController(TaskListService taskListService) {
        this.taskListService = taskListService;
    }


    @GetMapping
    public List<TaskListDTO> getTaskList(){
         return taskListService.listOfTaskList();
    }

    @PostMapping
    public TaskListDTO createTaskList(@RequestBody  TaskListDTO taskListDTO){
        return taskListService.createTaskList(taskListDTO);
    }

    @GetMapping("/task_list_id")
    public TaskListDTO getTaskList(@PathVariable("task_list_id") UUID id){
        return taskListService.getTaskList(id);
    }

    @PutMapping("/task_list_id")
    public TaskListDTO updateTaskList(@PathVariable("task_list_id") UUID id,@RequestBody TaskListDTO taskListDTO){
        return taskListService.updateTaskList(id,taskListDTO);
    }

    @DeleteMapping("/task_list_id")
    public void deteleteTaskList(@PathVariable("task_list_id") UUID id){
         taskListService.deteleTaskList(id);
    }
}
