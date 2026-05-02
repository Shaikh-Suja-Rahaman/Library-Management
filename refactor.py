import os
import shutil

workspace = "/Users/suja/Suja's Folder/bits spring"

# 1. Rename directories
dirs_to_rename = [
    ("src/main/java/com/library", "src/main/java/com/company"),
    ("src/test/java/com/library", "src/test/java/com/company"),
    ("src/main/webapp/WEB-INF/views/authors", "src/main/webapp/WEB-INF/views/departments"),
    ("src/main/webapp/WEB-INF/views/books", "src/main/webapp/WEB-INF/views/employees")
]

for old_dir, new_dir in dirs_to_rename:
    old_path = os.path.join(workspace, old_dir)
    new_path = os.path.join(workspace, new_dir)
    if os.path.exists(old_path):
        os.makedirs(os.path.dirname(new_path), exist_ok=True)
        shutil.move(old_path, new_path)

# 2. Rename files recursively
def rename_files(start_path):
    for root, dirs, files in os.walk(start_path):
        for name in files:
            new_name = name
            replacements = {
                "LibraryManagementApplication": "CompanyManagementApplication",
                "BookAuthorDTO": "EmployeeDepartmentDTO",
                "Author": "Department",
                "Book": "Employee"
            }
            for old, new in replacements.items():
                if old in new_name:
                    new_name = new_name.replace(old, new)
            
            if new_name != name:
                os.rename(os.path.join(root, name), os.path.join(root, new_name))

rename_files(os.path.join(workspace, "src"))

# 3. Content replacements
content_replacements = {
    "com.library": "com.company",
    "LibraryManagementApplication": "CompanyManagementApplication",
    "BookAuthorDTO": "EmployeeDepartmentDTO",
    "bookAuthorDTO": "employeeDepartmentDTO",
    "Author": "Department",
    "author": "department",
    "AUTHORS": "DEPARTMENTS",
    "Authors": "Departments",
    "Book": "Employee",
    "book": "employee",
    "BOOKS": "EMPLOYEES",
    "Books": "Employees",
    "Library Management System": "Company Management System",
    "library-management": "company-management",
    "Kushal S": "Shaikh Suja Rahaman",
    "Kushal": "Shaikh Suja Rahaman",
    "kushals256": "sujarahaman",
    
    # Author -> Department fields
    "nationality": "location",
    "Nationality": "Location",
    "birthYear": "establishedYear",
    "BirthYear": "EstablishedYear",
    "birth_year": "established_year",
    "bio": "description",
    "Bio": "Description",
    
    # Book -> Employee fields
    "title": "name",
    "Title": "Name",
    "genre": "role",
    "Genre": "Role",
    "publishedYear": "joinedYear",
    "PublishedYear": "JoinedYear",
    "published_year": "joined_year",
    "isbn": "email",
    "Isbn": "Email",
    "availableCopies": "salary",
    "AvailableCopies": "Salary",
    "available_copies": "salary"
}

def process_file_content(start_path):
    for root, dirs, files in os.walk(start_path):
        for name in files:
            if not (name.endswith(".java") or name.endswith(".jsp") or name.endswith(".md") or name.endswith(".xml") or name.endswith(".properties") or name.endswith(".css")):
                continue
                
            filepath = os.path.join(root, name)
            with open(filepath, 'r', encoding='utf-8') as f:
                content = f.read()
                
            new_content = content
            # Need to do replacements carefully. Let's do exact match replace.
            # Some replacements might overlap, e.g. "Author" and "Authors".
            # Python dict order is preserved, so we should process longer strings first if they conflict, but here we define order implicitly.
            # Actually dict order is insertion order.
            
            for old, new in content_replacements.items():
                new_content = new_content.replace(old, new)
                
            if new_content != content:
                with open(filepath, 'w', encoding='utf-8') as f:
                    f.write(new_content)

process_file_content(workspace)
print("Refactoring script completed.")
