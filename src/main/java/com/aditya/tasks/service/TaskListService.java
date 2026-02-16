package com.aditya.tasks.service;

import com.aditya.tasks.domain.dto.TaskListDto;
import com.aditya.tasks.domain.entities.TaskList;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

public interface TaskListService {
    List<TaskList> listTaskLists();
    TaskList createTaskList(TaskList taskList);

}
