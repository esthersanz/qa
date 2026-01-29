package com.ester.demo.qa_springboot.task;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class TaskServiceTest {

    @Test
    void create_shouldSaveTaskWithGivenTitle() {
        // Simulación del repo
        TaskRepository repo = mock(TaskRepository.class);
        TaskService service = new TaskService(repo);

        when(repo.save(any(Task.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // Creamos tarea
        Task result = service.create("Tarea test");

        // Assert
        ArgumentCaptor<Task> captor = ArgumentCaptor.forClass(Task.class);
        verify(repo).save(captor.capture());

        assertThat(captor.getValue().getTitle()).isEqualTo("Tarea test");
        assertThat(result.getTitle()).isEqualTo("Tarea test");
    }
}
