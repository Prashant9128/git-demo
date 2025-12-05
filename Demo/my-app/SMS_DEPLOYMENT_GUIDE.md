# Student Management System - Deployment Guide

## Project Summary
A complete Student Management System built with Java 21 LTS, Jakarta EE, Maven, and modern web technologies.

## Technology Stack
- **Java Runtime**: Java 21.0.7 LTS (Eclipse Adoptium JDK)
- **Build Tool**: Apache Maven 3.9.11
- **Packaging**: WAR (Web Application Archive)
- **Web Framework**: Jakarta EE 6.0 (Servlet API 6.0.0)
- **Frontend**: HTML5, CSS3, Vanilla JavaScript
- **Database**: In-memory HashMap (no external DB required)
- **API Format**: REST-like with JSON responses

## Project Structure

```
src/main/java/com/mycompany/app/
├── App.java                      (Entry point)
├── model/
│   └── Student.java              (Data Model - 7 properties)
├── service/
│   └── StudentService.java       (Business Logic - 12 methods)
└── servlet/
    └── StudentServlet.java       (HTTP Endpoints - 9 actions)

src/main/webapp/
├── index.html                    (User Interface)
├── css/
│   └── style.css                 (Styling - 300+ lines)
├── js/
│   └── script.js                 (Frontend Logic - 250+ lines)
└── WEB-INF/
    └── web.xml                   (Servlet Configuration)
```

## Features

### Backend API (StudentServlet)
Located at: `/api/students`

**GET Actions:**
- `?action=all` - Retrieve all students
- `?action=search&name=VALUE` - Search by student name
- `?action=course&course=VALUE` - Filter by course
- `?action=stats` - Get statistics (total, average GPA, courses)
- `?action=id&id=VALUE` - Get student by ID

**POST Actions:**
- `?action=add` - Create new student
- `?action=update` - Update existing student
- `?action=delete&id=VALUE` - Delete student

### Frontend UI
- **Dashboard**: Live statistics (total students, average GPA, courses offered)
- **Add Student Form**: Name, Email, Phone, Course, GPA
- **Search & Filter**: Search by name or filter by course
- **Student Cards**: Display all students with GPA badges (High/Medium/Low)
- **Edit Modal**: Update student information
- **Responsive Design**: Works on desktop, tablet, and mobile

### Data Model
**Student Class** - 7 Properties:
- id (unique identifier)
- name (student name)
- email (email address)
- phone (contact number)
- course (enrolled course)
- gpa (grade point average)
- enrollmentDate (registration date)

**Sample Data**: 4 pre-loaded students for testing
- IDs: 1001-1004
- Next ID starts at: 1005

## Building the Application

### Prerequisites
- Java 21 LTS (installed)
- Maven 3.9.11 (installed)

### Build Command
```bash
mvn clean package
```

**Output**: `target/my-app.war`

## Deployment Options

### Option 1: Apache Tomcat
1. Download Apache Tomcat 10.x or later
2. Copy `my-app.war` to `$TOMCAT_HOME/webapps/`
3. Start Tomcat
4. Access: `http://localhost:8080/my-app`

### Option 2: Embedded Servlet Container
Use any servlet container supporting Jakarta EE 6.0+:
- Apache Tomcat 10.x+
- GlassFish 6.x+
- Jetty 11+
- WildFly 27+

### Option 3: Docker Deployment
```dockerfile
FROM tomcat:10-jdk21
COPY target/my-app.war /usr/local/tomcat/webapps/
EXPOSE 8080
CMD ["catalina.sh", "run"]
```

## Testing the Application

### Manual Testing Steps
1. Open browser: `http://localhost:8080/my-app`
2. **Test Dashboard**: Verify statistics display
3. **Add Student**: Fill form and submit
4. **View List**: See new student in list
5. **Search**: Use search box to find students
6. **Filter**: Filter by course
7. **Edit**: Click student card, update, save
8. **Delete**: Remove a student from list
9. **Refresh**: Statistics should update automatically

### API Testing with cURL
```bash
# Get all students
curl http://localhost:8080/my-app/api/students?action=all

# Search by name
curl http://localhost:8080/my-app/api/students?action=search&name=John

# Filter by course
curl http://localhost:8080/my-app/api/students?action=course&course=Computer%20Science

# Get statistics
curl http://localhost:8080/my-app/api/students?action=stats

# Add new student
curl -X POST http://localhost:8080/my-app/api/students?action=add \
  -d "name=Jane&email=jane@example.com&phone=9876543210&course=Engineering&gpa=3.8"
```

## API Response Examples

### Get All Students
```json
[
  {
    "id": 1001,
    "name": "John Smith",
    "email": "john@example.com",
    "phone": "9876543210",
    "course": "Computer Science",
    "gpa": 3.9,
    "enrollmentDate": "2024-01-15"
  }
]
```

### Statistics
```json
{
  "totalStudents": 4,
  "averageGpa": 3.775,
  "courses": ["Computer Science", "Engineering", "Business"]
}
```

## Git History
- Commit: Java 17 → Java 21 LTS upgrade
- Commit: Maven WAR packaging configuration
- Commit: Complete Student Management System implementation

## Performance Characteristics
- **In-Memory Storage**: Data persists during application runtime
- **Response Time**: <100ms for typical operations
- **Concurrent Users**: Suitable for 10-50 concurrent users
- **Data Backup**: None (in-memory only)

## Future Enhancements
1. **Database Integration**: Replace HashMap with PostgreSQL/MySQL
2. **Authentication**: Add login/user management
3. **Authorization**: Role-based access control
4. **Persistence**: Save/load student data to file
5. **Export**: Generate PDF/Excel reports
6. **Pagination**: Handle large student lists
7. **Validation**: Enhanced input validation
8. **Error Handling**: Comprehensive error pages
9. **Logging**: Application logging framework
10. **Caching**: Redis for performance optimization

## Troubleshooting

### Port 8080 Already in Use
Change port in Tomcat `conf/server.xml` or use different port

### Blank Dashboard
Check browser console for JavaScript errors
Verify servlet is accessible at `/api/students`

### Students Not Persisting After Restart
This is expected - data is stored in-memory only
To persist data, migrate to a database

### CSS/JS Not Loading
Check browser console for 404 errors
Verify web application deployed correctly to `webapps/my-app`

## Contact & Support
For issues or enhancements, refer to the Java source code for implementation details.

---

**Built with Java 21 LTS • Jakarta EE • Maven • Modern Web Stack**
