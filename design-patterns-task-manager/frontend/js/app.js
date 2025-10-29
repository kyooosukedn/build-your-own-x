// API Base URL
const API_BASE_URL = 'http://localhost:8080/api/tasks';

// Initialize the application
document.addEventListener('DOMContentLoaded', () => {
    loadTasks();
    loadNotifications();
});

// Show different pattern sections
function showFactory() {
    hideAllSections();
    document.getElementById('factory-section').classList.remove('hidden');
    document.getElementById('task-list').classList.remove('hidden');
}

function showStrategy() {
    hideAllSections();
    document.getElementById('strategy-section').classList.remove('hidden');
}

function showDecorator() {
    hideAllSections();
    document.getElementById('decorator-section').classList.remove('hidden');
    populateTaskDropdown();
}

function showObserver() {
    hideAllSections();
    document.getElementById('observer-section').classList.remove('hidden');
    loadNotifications();
}

function showSingleton() {
    hideAllSections();
    document.getElementById('singleton-section').classList.remove('hidden');
}

function hideAllSections() {
    document.querySelectorAll('.section').forEach(section => {
        if (section.id !== 'task-list') {
            section.classList.add('hidden');
        }
    });
}

// FACTORY PATTERN: Create Task
async function createTask() {
    const type = document.getElementById('taskType').value;
    const title = document.getElementById('taskTitle').value;
    const description = document.getElementById('taskDescription').value;

    if (!title || !description) {
        alert('Please fill in all fields');
        return;
    }

    try {
        const response = await fetch(API_BASE_URL, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ type, title, description })
        });

        if (response.ok) {
            const task = await response.json();
            document.getElementById('factoryResult').innerHTML = `
                <h3 style="color: green;">✓ Task Created Successfully!</h3>
                <p><strong>Pattern Used:</strong> Factory Pattern</p>
                <p><strong>ID:</strong> ${task.id}</p>
                <p><strong>Type:</strong> ${task.type}</p>
                <p><strong>Priority:</strong> ${task.priority}</p>
                <p><strong>Estimated Hours:</strong> ${task.estimatedHours}h</p>
                <p><strong>Due Date:</strong> ${new Date(task.dueDate).toLocaleDateString()}</p>
                <p><em>The Factory Pattern automatically configured this task based on its type!</em></p>
            `;

            // Clear form
            document.getElementById('taskTitle').value = '';
            document.getElementById('taskDescription').value = '';

            // Reload tasks
            loadTasks();
            loadNotifications();
        }
    } catch (error) {
        console.error('Error creating task:', error);
        alert('Failed to create task. Make sure the backend is running.');
    }
}

// Load and display tasks
async function loadTasks() {
    try {
        const response = await fetch(API_BASE_URL);
        const tasks = await response.json();

        const container = document.getElementById('tasks-container');

        if (tasks.length === 0) {
            container.innerHTML = '<p style="text-align: center; color: #999;">No tasks yet. Create one using the Factory Pattern!</p>';
            return;
        }

        container.innerHTML = tasks.map(task => `
            <div class="task-item">
                <h3>${task.title}</h3>
                <p>${task.description}</p>
                <div class="task-meta">
                    <span class="task-badge badge-${task.type.toLowerCase()}">${task.type}</span>
                    <span class="task-badge badge-${task.priority.toLowerCase()}">${task.priority}</span>
                    <span>📅 ${new Date(task.dueDate).toLocaleDateString()}</span>
                    <span>⏱️ ${task.estimatedHours}h</span>
                    <span>Status: ${task.status}</span>
                </div>
            </div>
        `).join('');
    } catch (error) {
        console.error('Error loading tasks:', error);
    }
}

// STRATEGY PATTERN: Apply prioritization strategy
async function applyStrategy() {
    const strategy = document.getElementById('strategyType').value;

    try {
        const response = await fetch(`${API_BASE_URL}/prioritized?strategy=${strategy}`);
        const tasks = await response.json();

        const resultDiv = document.getElementById('strategyResult');
        resultDiv.innerHTML = `
            <h3 style="color: green;">✓ Strategy Applied: ${strategy}</h3>
            <p><strong>Pattern Used:</strong> Strategy Pattern</p>
            <p><em>Tasks are now sorted using the ${strategy.toLowerCase()} strategy!</em></p>
            <div style="margin-top: 15px;">
                ${tasks.map((task, index) => `
                    <div style="padding: 10px; background: white; margin: 5px 0; border-radius: 5px; border-left: 3px solid #667eea;">
                        <strong>#${index + 1}</strong> - ${task.title}
                        <span class="task-badge badge-${task.priority.toLowerCase()}">${task.priority}</span>
                        <span style="margin-left: 10px;">⏱️ ${task.estimatedHours}h</span>
                        ${task.dueDate ? `<span style="margin-left: 10px;">📅 ${new Date(task.dueDate).toLocaleDateString()}</span>` : ''}
                    </div>
                `).join('')}
            </div>
        `;
    } catch (error) {
        console.error('Error applying strategy:', error);
    }
}

// DECORATOR PATTERN: Decorate task
async function decorateTask() {
    const taskId = document.getElementById('decorateTaskId').value;
    const checkboxes = document.querySelectorAll('#decorator-section input[type="checkbox"]:checked');
    const decorators = Array.from(checkboxes).map(cb => cb.value);

    if (!taskId) {
        alert('Please select a task');
        return;
    }

    if (decorators.length === 0) {
        alert('Please select at least one decorator');
        return;
    }

    try {
        const response = await fetch(`${API_BASE_URL}/${taskId}/decorate`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ decorators })
        });

        const result = await response.json();

        document.getElementById('decoratorResult').innerHTML = `
            <h3 style="color: green;">✓ Task Decorated Successfully!</h3>
            <p><strong>Pattern Used:</strong> Decorator Pattern</p>
            <p><strong>Applied Decorators:</strong> ${decorators.join(', ')}</p>
            <div style="margin-top: 10px; padding: 10px; background: white; border-radius: 5px;">
                <p><strong>Enhanced Description:</strong> ${result.description}</p>
                <p><strong>Estimated Cost:</strong> $${result.cost.toFixed(2)}</p>
                <p><strong>Complexity Score:</strong> ${result.complexityScore}/10</p>
            </div>
            <p style="margin-top: 10px;"><em>The Decorator Pattern dynamically added features to the task without modifying its structure!</em></p>
        `;
    } catch (error) {
        console.error('Error decorating task:', error);
    }
}

// Populate task dropdown for decorator
async function populateTaskDropdown() {
    try {
        const response = await fetch(API_BASE_URL);
        const tasks = await response.json();

        const select = document.getElementById('decorateTaskId');
        select.innerHTML = tasks.map(task =>
            `<option value="${task.id}">#${task.id} - ${task.title}</option>`
        ).join('');
    } catch (error) {
        console.error('Error loading tasks:', error);
    }
}

// OBSERVER PATTERN: Load notifications
async function loadNotifications() {
    try {
        const response = await fetch(`${API_BASE_URL}/notifications`);
        const notifications = await response.json();

        const container = document.getElementById('notificationsList');

        if (notifications.length === 0) {
            container.innerHTML = '<p style="text-align: center; color: #999;">No notifications yet</p>';
            return;
        }

        container.innerHTML = `
            <h3>Recent Notifications (Observer Pattern)</h3>
            <p><em>These notifications were triggered automatically when tasks were created, updated, or deleted.</em></p>
            ${notifications.map(notif => `
                <div class="notification-item">📢 ${notif}</div>
            `).join('')}
        `;
    } catch (error) {
        console.error('Error loading notifications:', error);
    }
}

// SINGLETON PATTERN: Get configuration
async function getConfiguration() {
    const key = document.getElementById('configKey').value;

    if (!key) {
        alert('Please enter a configuration key');
        return;
    }

    try {
        const response = await fetch(`${API_BASE_URL}/config/${key}`);
        const config = await response.json();

        document.getElementById('singletonResult').innerHTML = `
            <h3 style="color: green;">✓ Configuration Retrieved</h3>
            <p><strong>Pattern Used:</strong> Singleton Pattern</p>
            <p><strong>Key:</strong> ${config.key}</p>
            <p><strong>Value:</strong> ${config.value}</p>
            <p style="margin-top: 10px;"><em>The ConfigurationManager is a singleton - only one instance exists throughout the entire application lifecycle!</em></p>
            <div style="margin-top: 15px; padding: 10px; background: #f0f0f0; border-radius: 5px;">
                <p><strong>Try these keys:</strong></p>
                <ul style="margin-left: 20px; margin-top: 5px;">
                    <li>app.name</li>
                    <li>app.version</li>
                    <li>max.tasks.per.user</li>
                    <li>notification.enabled</li>
                    <li>default.priority</li>
                </ul>
            </div>
        `;
    } catch (error) {
        console.error('Error getting configuration:', error);
    }
}

// Initial view
showFactory();
