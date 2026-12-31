# Resolving Merge Conflicts in `test4` with `main`

Follow the below steps to resolve merge conflicts between the `main` branch and the `test4` branch.
                Here **Target Branch** is Main 
                   **Source Branch** is test4
### Step 1: Switch to the `test4` branch

```bash
git switch test4
```

### Step 2: Fetch the latest remote changes

```bash
git fetch origin
```

### Step 3: Merge `main` into `test4`

```bash
git merge origin/main
```

### Step 4: Check for conflicting files

```bash
git status
```

### Step 5: Resolve conflicts in STS (Spring Tool Suite)

- Open the conflicting files in STS.
- Identify the conflicting code sections.
- Choose the correct code from either branch or manually combine the changes.
- Save the resolved files.

### Step 6: Stage the resolved files

```bash
git add .
```

### Step 7: Commit the conflict resolution

```bash
git commit -m "Resolved merge conflicts with main"
```

### Step 8: Push the updated `test4` branch

```bash
git push origin test4
```

---

### Important Notes

- Make sure you are on the `test4` branch before starting the merge.
- Always fetch the latest remote changes before merging.
- Carefully review all conflicting files before committing.
- Ensure the application builds successfully after resolving conflicts.

**Result:** The latest changes from `main` are merged into `test4`, and the resolved changes are pushed to the remote repository.


