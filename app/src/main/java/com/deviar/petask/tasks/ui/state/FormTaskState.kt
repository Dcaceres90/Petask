package com.deviar.petask.tasks.ui.state
data class FormTaskState (
    var title: String = "",
    var taskEdit: TaskState = TaskState(),
    var showDialog: Boolean = false,
    var isEditTask: Boolean = false,
    var isEmptyTitleTask: Boolean = false,
)