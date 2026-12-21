const dateLabel = document.querySelector("#today-label");
const now = new Date();
dateLabel.textContent = new Intl.DateTimeFormat("en", { weekday: "long", day: "2-digit", month: "long" }).format(now).toUpperCase();

const list = document.querySelector("#task-list");
const total = document.querySelector("#task-total");
function refreshTasks() {
  const tasks = [...list.querySelectorAll(".task")];
  const open = tasks.filter(task => !task.querySelector("input").checked).length;
  total.textContent = open + (open === 1 ? " task" : " tasks") + " left";
  tasks.forEach(task => task.classList.toggle("done", task.querySelector("input").checked));
}
list.addEventListener("change", refreshTasks);
refreshTasks();

document.querySelector("#add-task").addEventListener("click", () => {
  const title = window.prompt("What's one thing you'd like to do?");
  if (!title || !title.trim()) return;
  const safeTitle = title.trim().replace(/[&<>"']/g, char => ({"&":"&amp;","<":"&lt;",">":"&gt;",'"':"&quot;","'":"&#39;"}[char]));
  const item = document.createElement("label");
  item.className = "task";
  item.innerHTML = '<input type="checkbox"><span class="checkmark"></span><span class="task-copy"><b>' + safeTitle + '</b><small>Just added · Make it happen</small></span><span class="task-time">NEXT</span>';
  list.append(item);
  refreshTasks();
  item.scrollIntoView({ behavior: "smooth", block: "center" });
});