// Show student's name

function showWelcome() {

    let name = document.getElementById("studentName").value;

    if (name === "") {
        alert("Please enter your name");
        return;
    }

    document.getElementById("welcome").innerText =
        "Welcome, " + name + "!";

}


// Add a new task

function addTask() {

    let input = document.getElementById("taskInput");

    let task = input.value;

    if (task === "") {
        alert("Please enter a task");
        return;
    }

    // Create list item

    let li = document.createElement("li");

    li.innerHTML = `
        <span onclick="completeTask(this)">
            ${task}
        </span>

        <button
            class="delete"
            onclick="deleteTask(this)">
            Delete
        </button>
    `;

    // Add task to list

    document.getElementById("taskList").appendChild(li);

    // Clear input

    input.value = "";

    updateCounter();
}


// Complete / uncomplete task

function completeTask(task) {

    task.classList.toggle("completed");

    updateCounter();
}


// Delete task

function deleteTask(button) {

    button.parentElement.remove();

    updateCounter();
}


// Update pending task counter

function updateCounter() {

    let tasks = document.querySelectorAll("#taskList li");

    let pending = 0;

    tasks.forEach(function(task) {

        if (!task.querySelector("span").classList.contains("completed")) {
            pending++;
        }

    });

    document.getElementById("counter").innerText =
        "Pending Tasks: " + pending;
}