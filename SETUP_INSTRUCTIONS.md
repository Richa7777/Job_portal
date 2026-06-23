# Job Portal Management System - Setup Instructions

## Database Setup

### Step 1: Create the Database

Open MySQL Workbench or MySQL CLI and execute the SQL script:

```bash
mysql -u root -p < database_setup.sql
```

Or copy and paste the contents of `database_setup.sql` into MySQL Workbench and execute.

### Step 2: Verify the Database

Check that the database was created:
```sql
SELECT * FROM job_portal.users;
```

You should see the test data:
- Admin User (admin@jobportal.com, password: admin123, role: Admin)
- XYZ Technology (xyz@job.com, password: xyz456, role: Employer)
- John Seeker (john@example.com, password: john123, role: JobSeeker)

## Java Setup

### Step 1: Set JAVA_HOME

Before building the project, set your JAVA_HOME environment variable:

**Windows (PowerShell):**
```powershell
$env:JAVA_HOME = "C:\Program Files\Java\jdk-26" # Adjust path to your JDK
$env:Path = "$env:JAVA_HOME\bin;" + $env:Path
```

**Windows (Command Prompt):**
```cmd
set JAVA_HOME=C:\Program Files\Java\jdk-26
set PATH=%JAVA_HOME%\bin;%PATH%
```

### Step 2: Build the Project

```bash
cd "C:\Users\Dell\OneDrive\Desktop\Assignment java 2\JobPortalManagementSystem"
mvnw clean compile
```

### Step 3: Run the Application

```bash
mvnw javafx:run
```

Or use the JavaFX Maven Plugin directly:
```bash
mvnw clean javafx:run
```

## Login Testing

Use these credentials to test the login:

| User Type | Email | Password |
|-----------|-------|----------|
| Admin | admin@jobportal.com | admin123 |
| Employer | xyz@job.com | xyz456 |
| JobSeeker | john@example.com | john123 |

## Troubleshooting

### Issue: "JAVA_HOME not found"
**Solution:** Set the JAVA_HOME environment variable as described above.

### Issue: "Database connection failed"
**Solution:** 
- Verify MySQL is running
- Check that the database name is correct in `DatabaseConnection.java` (should be "jobportal")
- Verify your MySQL credentials in `DatabaseConnection.java`

### Issue: "No matching FXML file"
**Solution:** Ensure all FXML files are in `src/main/resources/com.jobportal/` directory

## Database Schema

The database includes the following tables:

- **users**: All system users (Admin, Employer, JobSeeker)
- **jobs**: Job postings by employers
- **applications**: Job applications from seekers
- **resume**: Resume information for job seekers
