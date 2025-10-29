# Design Patterns Task Manager

A full-stack task management application demonstrating **Gang of Four (GoF) Design Patterns** in action using **Java Spring Boot** backend and **JavaScript** frontend.

## 🎯 Project Overview

This project showcases **5 essential design patterns** through a practical, functioning task management system:

1. **Singleton Pattern** - Configuration Management
2. **Factory Pattern** - Task Creation
3. **Observer Pattern** - Event Notifications
4. **Strategy Pattern** - Task Prioritization Algorithms
5. **Decorator Pattern** - Dynamic Task Enhancement

## 🏗️ Architecture

```
design-patterns-task-manager/
├── backend/                    # Java Spring Boot Application
│   ├── src/main/java/com/designpatterns/taskmanager/
│   │   ├── patterns/          # Design Pattern Implementations
│   │   │   ├── singleton/     # Singleton Pattern
│   │   │   ├── factory/       # Factory Pattern
│   │   │   ├── observer/      # Observer Pattern
│   │   │   ├── strategy/      # Strategy Pattern
│   │   │   └── decorator/     # Decorator Pattern
│   │   ├── model/             # Task Entity
│   │   ├── service/           # Business Logic
│   │   ├── controller/        # REST API
│   │   └── TaskManagerApplication.java
│   └── pom.xml
└── frontend/                   # Vanilla JavaScript Application
    ├── index.html
    ├── css/styles.css
    └── js/app.js
```

## 🎨 Design Patterns Explained

### 1. Singleton Pattern 🔒
**Purpose**: Ensures only one instance of ConfigurationManager exists throughout the application.

**Implementation**: `patterns/singleton/ConfigurationManager.java`

**Use Case**: Global application configuration accessible from anywhere.

**Key Features**:
- Thread-safe using Bill Pugh Singleton Design
- Prevents cloning and multiple instantiation
- Manages app-wide settings

**Example**:
```java
ConfigurationManager config = ConfigurationManager.getInstance();
String appName = config.getConfiguration("app.name");
```

### 2. Factory Pattern 🏭
**Purpose**: Encapsulates object creation logic for different task types.

**Implementation**: `patterns/factory/TaskFactory.java`

**Use Case**: Create pre-configured tasks based on type (Bug, Feature, Enhancement, etc.)

**Key Features**:
- Automatic task configuration based on type
- Sets default priority, estimated hours, due dates
- Adds appropriate tags

**Example**:
```java
Task bugTask = TaskFactory.createBugTask("Fix login issue", "Users cannot login");
// Automatically configured with HIGH priority, 4 hours estimate, 2-day deadline
```

### 3. Observer Pattern 👀
**Purpose**: Notifies multiple observers when task events occur.

**Implementation**: `patterns/observer/TaskSubject.java`, `LoggingObserver.java`, `NotificationObserver.java`

**Use Case**: Real-time notifications and logging when tasks are created, updated, or deleted.

**Key Features**:
- Multiple observers can subscribe to task events
- Decoupled notification system
- Extensible - easy to add new observers

**Example**:
```java
taskSubject.attach(new LoggingObserver());
taskSubject.attach(new NotificationObserver());
// Both observers are automatically notified when tasks change
```

### 4. Strategy Pattern 🎯
**Purpose**: Defines different algorithms for task prioritization that can be swapped at runtime.

**Implementation**: `patterns/strategy/PriorityStrategy.java` with three strategies:
- **PriorityBasedStrategy** - Sort by priority level (Critical → Low)
- **DeadlineBasedStrategy** - Sort by due date (earliest first)
- **EffortBasedStrategy** - Sort by estimated hours (quick wins first)

**Use Case**: Different team workflows need different prioritization methods.

**Key Features**:
- Runtime strategy selection
- Easy to add new prioritization algorithms
- No modification needed to existing code

**Example**:
```java
taskPrioritizer.setStrategy(new DeadlineBasedStrategy());
List<Task> prioritized = taskPrioritizer.prioritizeTasks(tasks);
```

### 5. Decorator Pattern 🎁
**Purpose**: Dynamically adds features to tasks without modifying their structure.

**Implementation**: `patterns/decorator/TaskDecorator.java` with decorators:
- **UrgentTaskDecorator** - Increases cost by 50%, adds complexity
- **CodeReviewDecorator** - Adds 2 hours, requires review
- **TestingRequiredDecorator** - Adds 25% cost, testing needed
- **DocumentationDecorator** - Adds 1.5 hours, documentation needed

**Use Case**: Add requirements to tasks without changing the Task class.

**Key Features**:
- Stack multiple decorators
- Calculates enhanced cost and complexity
- Preserves original task data

**Example**:
```java
TaskComponent task = new BasicTask(myTask);
task = new UrgentTaskDecorator(task);
task = new TestingRequiredDecorator(task);
// Task now has urgency and testing requirements
```

## 🚀 Getting Started

### Prerequisites
- **Java 17+** (JDK installed)
- **Maven 3.6+**
- **Modern web browser** (Chrome, Firefox, Safari)

### Backend Setup

1. Navigate to the backend directory:
```bash
cd design-patterns-task-manager/backend
```

2. Build the project:
```bash
mvn clean install
```

3. Run the application:
```bash
mvn spring-boot:run
```

The backend will start on `http://localhost:8080`

**API Endpoints**:
```
POST   /api/tasks                    - Create task (Factory)
GET    /api/tasks                    - Get all tasks
GET    /api/tasks/prioritized        - Get prioritized tasks (Strategy)
GET    /api/tasks/{id}               - Get task by ID
PUT    /api/tasks/{id}               - Update task
DELETE /api/tasks/{id}               - Delete task
POST   /api/tasks/{id}/decorate      - Decorate task (Decorator)
GET    /api/tasks/notifications      - Get notifications (Observer)
GET    /api/tasks/config/{key}       - Get config (Singleton)
```

### Frontend Setup

1. Navigate to the frontend directory:
```bash
cd design-patterns-task-manager/frontend
```

2. Open `index.html` in your browser:
```bash
# On macOS
open index.html

# On Linux
xdg-open index.html

# On Windows
start index.html

# Or use a simple HTTP server
python3 -m http.server 8000
# Then visit http://localhost:8000
```

## 🎮 Using the Application

### 1. Create Tasks (Factory Pattern)
- Select task type (Bug, Feature, Enhancement, Documentation, Research)
- Enter title and description
- Click "Create Task"
- Notice how the factory automatically configures priority, hours, and deadline!

### 2. View Notifications (Observer Pattern)
- Click "Observer" → "View Notifications"
- See real-time notifications for all task events
- Each action triggers multiple observers (logging + notifications)

### 3. Prioritize Tasks (Strategy Pattern)
- Click "Strategy" → "Prioritize Tasks"
- Select a strategy:
  - **Priority-Based**: Critical tasks first
  - **Deadline-Based**: Earliest deadlines first
  - **Effort-Based**: Quick wins first
- Click "Apply Strategy" to see re-ordered tasks

### 4. Decorate Tasks (Decorator Pattern)
- Click "Decorator" → "Decorate Task"
- Select a task from the dropdown
- Check decorators: Urgent, Code Review, Testing, Documentation
- Click "Decorate Task"
- See enhanced cost and complexity calculations!

### 5. View Configuration (Singleton Pattern)
- Click "Singleton" → "View Config"
- Enter a config key (e.g., `app.name`)
- See the singleton pattern in action
- Try multiple requests - same instance every time!

## 🧪 Testing the Patterns

### Test Singleton Pattern:
```bash
curl http://localhost:8080/api/tasks/config/app.name
curl http://localhost:8080/api/tasks/config/app.version
# Same ConfigurationManager instance handles both requests
```

### Test Factory Pattern:
```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{"type":"BUG","title":"Test Bug","description":"Testing factory"}'
# Creates a bug with HIGH priority and 4-hour estimate automatically
```

### Test Strategy Pattern:
```bash
curl http://localhost:8080/api/tasks/prioritized?strategy=PRIORITY
curl http://localhost:8080/api/tasks/prioritized?strategy=DEADLINE
curl http://localhost:8080/api/tasks/prioritized?strategy=EFFORT
# Same tasks, different order based on strategy
```

### Test Decorator Pattern:
```bash
curl -X POST http://localhost:8080/api/tasks/1/decorate \
  -H "Content-Type: application/json" \
  -d '{"decorators":["URGENT","TESTING"]}'
# Returns enhanced task with increased cost and complexity
```

### Test Observer Pattern:
```bash
# Create, update, or delete tasks, then check notifications:
curl http://localhost:8080/api/tasks/notifications
# See all triggered notifications
```

## 📚 Learning Outcomes

After exploring this project, you'll understand:

✅ **Singleton Pattern** - Global instance management, thread safety
✅ **Factory Pattern** - Object creation encapsulation, extensibility
✅ **Observer Pattern** - Event-driven architecture, loose coupling
✅ **Strategy Pattern** - Algorithm interchangeability, runtime behavior
✅ **Decorator Pattern** - Dynamic feature addition, composition over inheritance

## 🔧 Technology Stack

**Backend**:
- Java 17
- Spring Boot 3.1.5
- Spring Data JPA
- H2 Database (in-memory)
- Maven

**Frontend**:
- Vanilla JavaScript (ES6+)
- HTML5
- CSS3 (Grid, Flexbox, Gradients)

## 📖 Further Reading

- [Design Patterns: Elements of Reusable Object-Oriented Software](https://en.wikipedia.org/wiki/Design_Patterns) (Gang of Four)
- [Refactoring Guru - Design Patterns](https://refactoring.guru/design-patterns)
- [Spring Framework Documentation](https://spring.io/projects/spring-framework)

## 🤝 Contributing

Feel free to:
- Add more design patterns (Adapter, Facade, Proxy, etc.)
- Enhance the UI
- Add more task features
- Improve test coverage

## 📝 License

This project is open source and available for educational purposes.

## 👨‍💻 Author

Built as a demonstration of Gang of Four design patterns in a real-world full-stack application.

---

**Happy Learning! 🚀**

Remember: Design patterns are tools, not rules. Use them when they solve a real problem, not just because they exist!
