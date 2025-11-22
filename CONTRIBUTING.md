# Contributing to Advanced Mobile Automation Framework

Thank you for considering contributing to this project! Here are some guidelines to help you get started.

## How to Contribute

### Reporting Bugs

If you find a bug, please create an issue on GitHub with:
- A clear and descriptive title
- Steps to reproduce the issue
- Expected behavior
- Actual behavior
- Screenshots (if applicable)
- Environment details (OS, Java version, etc.)

### Suggesting Enhancements

Enhancement suggestions are welcome! Please create an issue with:
- A clear and descriptive title
- Detailed description of the proposed feature
- Why this enhancement would be useful
- Any alternative solutions you've considered

### Pull Requests

1. **Fork the repository** and create your branch from `main`
2. **Follow coding standards**:
   - Use meaningful variable and method names
   - Add comments for complex logic
   - Follow Java naming conventions
   - Write clean, readable code

3. **Write tests** for new features

4. **Update documentation** if you're changing functionality

5. **Ensure tests pass**:
   ```bash
   mvn clean test
   ```

6. **Create a Pull Request** with:
   - Clear title and description
   - Reference to related issues
   - Screenshots/GIFs if UI changes

### Code Review Process

1. At least one maintainer will review your PR
2. Address any feedback or requested changes
3. Once approved, your PR will be merged

## Development Setup

```bash
# Clone your fork
git clone https://github.com/YOUR_USERNAME/appium-framework.git

# Add upstream remote
git remote add upstream https://github.com/Ankits3858/appium-framework.git

# Create a branch
git checkout -b feature/amazing-feature

# Make your changes and commit
git commit -m "Add amazing feature"

# Push to your fork
git push origin feature/amazing-feature
```

## Code Style

- Follow standard Java conventions
- Use 4 spaces for indentation
- Maximum line length: 120 characters
- Use meaningful names for variables and methods
- Add JavaDoc comments for public methods

## Testing Guidelines

- Write unit tests for utilities
- Write integration tests for features
- Ensure all tests pass before submitting PR
- Aim for >80% code coverage

## Commit Message Guidelines

Use clear and meaningful commit messages:

```
feat: Add new login page object
fix: Correct screenshot capture logic
docs: Update README with new examples
test: Add tests for API utilities
refactor: Improve driver initialization
```

## Questions?

Feel free to reach out:
- Email: ankit.a0523114022@gmail.com
- LinkedIn: [Ankit Kumar](https://www.linkedin.com/in/ankit-kumar-58673221b/)

Thank you for contributing! 🎉
