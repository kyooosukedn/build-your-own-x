# Quick Start Guide

## 🚀 Get Running in 5 Minutes!

### Step 1: Start the Backend
```bash
cd design-patterns-task-manager
./start-backend.sh
```

Wait for the message: "Design Patterns Task Manager API is running!"

### Step 2: Open Frontend (in a new terminal)
```bash
cd design-patterns-task-manager
./start-frontend.sh
```

### Step 3: Open Your Browser
Navigate to: **http://localhost:8000**

---

## ✨ Quick Demo

### Test All 5 Patterns in 2 Minutes:

**1. Factory Pattern** (30 seconds)
- Click on any pattern card to start
- Select "Bug" as task type
- Enter title: "Fix login issue"
- Enter description: "Users can't login"
- Click "Create Task"
- ✅ Notice auto-configured priority, hours, and deadline!

**2. Observer Pattern** (15 seconds)
- Click "Observer" card
- Click "View Notifications"
- ✅ See the notification about your created task!

**3. Strategy Pattern** (30 seconds)
- Click "Strategy" card
- Try different strategies:
  - Priority-Based
  - Deadline-Based
  - Effort-Based
- Click "Apply Strategy" for each
- ✅ Watch tasks re-order differently!

**4. Decorator Pattern** (30 seconds)
- Click "Decorator" card
- Select your task from dropdown
- Check "Urgent" and "Testing Required"
- Click "Decorate Task"
- ✅ See the cost and complexity increase!

**5. Singleton Pattern** (15 seconds)
- Click "Singleton" card
- Enter key: `app.name`
- Click "Get Config"
- ✅ Same instance every time!

---

## 📁 What You Built

```
✅ 5 Design Patterns implemented
✅ 23 Java classes (backend)
✅ Full REST API with 8 endpoints
✅ Interactive web UI with JavaScript
✅ Complete documentation
✅ Ready to demo in interviews!
```

## 🎓 Learning Path

1. **Read the code**: Start with `TaskManagerApplication.java`
2. **Study patterns**: Each pattern is in its own package
3. **Modify it**: Add your own patterns or features
4. **Interview ready**: Explain each pattern with real code!

---

## 🐛 Troubleshooting

**Backend won't start?**
- Check Java 17+ installed: `java -version`
- Check Maven installed: `mvn -version`
- Check port 8080 is free: `lsof -i :8080`

**Frontend won't load?**
- Check port 8000 is free: `lsof -i :8000`
- Try opening `index.html` directly in browser

**CORS errors?**
- Ensure backend is running first
- Check console for errors
- Verify API URL in `js/app.js`

---

## 📚 Next Steps

- Add more patterns (Adapter, Proxy, Facade)
- Add persistence (switch from H2 to PostgreSQL)
- Add authentication
- Deploy to cloud (Heroku, AWS, Azure)
- Add more task features
- Write unit tests

---

**Built with ❤️ to demonstrate Gang of Four patterns**

Ready to ace that interview? 💪
