from weasyprint import HTML

# Consolidated and finalized HTML content for the README documentation
readme_html = """
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <style>
        @page {
            size: A4;
            margin: 15mm 12mm;
            background-color: #f4f7f9;
        }
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            line-height: 1.6;
            color: #333;
            margin: 0;
            padding: 0;
        }
        .header {
            background-color: #2c3e50;
            color: white;
            padding: 40px 20px;
            margin: -15mm -12mm 30px -12mm;
            text-align: center;
            border-bottom: 5px solid #3498db;
        }
        h1 { margin: 0; font-size: 24pt; letter-spacing: 1px; }
        .container { padding: 0 10px; }
        h2 { color: #2980b9; border-bottom: 2px solid #3498db; padding-bottom: 5px; margin-top: 25px; }
        h3 { color: #2c3e50; margin-top: 20px; }
        .feature-box {
            background: white;
            padding: 15px;
            border-radius: 8px;
            border-left: 5px solid #3498db;
            margin-bottom: 15px;
            box-shadow: 0 2px 5px rgba(0,0,0,0.05);
        }
        code {
            background-color: #e8f0f2;
            padding: 2px 5px;
            border-radius: 3px;
            font-family: 'Consolas', monospace;
            font-size: 0.95em;
        }
        pre {
            background-color: #282c34;
            color: #abb2bf;
            padding: 15px;
            border-radius: 5px;
            font-family: 'Consolas', monospace;
            overflow-x: auto;
        }
        .tech-stack {
            display: table;
            width: 100%;
            margin-top: 10px;
        }
        .tech-item {
            display: table-row;
        }
        .tech-label {
            display: table-cell;
            font-weight: bold;
            padding: 8px;
            width: 30%;
            border-bottom: 1px solid #dee2e6;
        }
        .tech-desc {
            display: table-cell;
            padding: 8px;
            border-bottom: 1px solid #dee2e6;
        }
    </style>
</head>
<body>
    <div class="header">
        <h1>Task Management System</h1>
        <p>Comprehensive Documentation & Technical Guide</p>
    </div>

    <div class="container">
        <div class="section">
            <h2>🚀 Project Overview</h2>
            <p>A sophisticated Java 17+ application designed to manage diverse task workflows. This system utilizes advanced object-oriented patterns and functional programming to provide a secure, scalable, and efficient environment for task assignment and prioritization.</p>
        </div>

        <div class="section">
            <h2>🛠️ Technical Architecture</h2>
            
            <div class="feature-box">
                <h3>1. Domain Modeling (Sealed Hierarchy)</h3>
                <p>The system employs a restricted class hierarchy to ensure architectural integrity. The base <code>Task</code> class is extended by <code>ScheduledTask</code>, which is <code>sealed</code> to control inheritance, permitting only <code>TaskManager</code> to act as a non-sealed extension.</p>
            </div>

            <div class="feature-box">
                <h3>2. Modern Data Carriers</h3>
                <p>Utilizes <strong>Java Records</strong> (<code>UserRecord.java</code>) for immutable data storage. This modern feature reduces boilerplate code while ensuring that user data remains consistent throughout the application lifecycle.</p>
            </div>

            <div class="feature-box">
                <h3>3. Custom Sorting & Filtering</h3>
                <p>Features a dedicated <code>TaskComparator</code> for ranking tasks by priority levels. The system leverages the <strong>Java Stream API</strong> for complex data operations, including grouping tasks by priority and filtering based on custom predicates.</p>
            </div>
        </div>

        <div class="section">
            <h2>📂 Project Structure</h2>
            <div class="tech-stack">
                <div class="tech-item">
                    <div class="tech-label"><code>Task.java</code></div>
                    <div class="tech-desc">Abstract base class for all task types.</div>
                </div>
                <div class="tech-item">
                    <div class="tech-label"><code>SimpleTask.java</code></div>
                    <div class="tech-desc">Concrete implementation for basic tasks.</div>
                </div>
                <div class="tech-item">
                    <div class="tech-label"><code>TaskManager.java</code></div>
                    <div class="tech-desc">Central controller handling assignments and filtering.</div>
                </div>
                <div class="tech-item">
                    <div class="tech-label"><code>UserRecord.java</code></div>
                    <div class="tech-desc">Immutable data record for user profiles.</div>
                </div>
                <div class="tech-item">
                    <div class="tech-label"><code>TaskComparator.java</code></div>
                    <div class="tech-desc">Comparator logic for priority-based sorting.</div>
                </div>
            </div>
        </div>

        <div class="section">
            <h2>🔧 Installation & Execution</h2>
            <p><strong>Requirement:</strong> JDK 17 or higher.</p>
            <pre>
# Compile the source files
javac *.java

# Execute the main application
java Main
            </pre>
        </div>

        <div class="section">
            <h2>📊 Key Skills Demonstrated</h2>
            <ul>
                <li><strong>Advanced OOP:</strong> Sealed classes, bounded generics, and interface-driven design.</li>
                <li><strong>Functional Programming:</strong> Stream API, Lambda expressions, and Predicates.</li>
                <li><strong>Collections:</strong> Efficient use of <code>HashMap</code>, <code>HashSet</code>, and <code>LinkedHashMap</code>.</li>
                <li><strong>Modern Java:</strong> Record classes and Pattern Matching for <code>instanceof</code>.</li>
            </ul>
        </div>
    </div>
</body>
</html>
"""

# Save the final documentation to PDF
HTML(string=readme_html).write_pdf("Task_Management_System_Final_README.pdf")
