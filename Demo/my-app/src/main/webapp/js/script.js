// Greeting function
function greetUser() {
    const name = prompt('Enter your name:', 'Guest');
    if (name) {
        alert(`Welcome, ${name}! 👋 This is a Java 21 web application built with Maven.`);
        console.log(`User greeted: ${name}`);
    }
}

// Form submission handler
function handleSubmit(event) {
    event.preventDefault();
    
    const form = event.target;
    const formData = new FormData(form);
    
    // Get form values
    const name = form.querySelector('input[type="text"]').value;
    const email = form.querySelector('input[type="email"]').value;
    const message = form.querySelector('textarea').value;
    
    // Validate
    if (!name || !email || !message) {
        alert('Please fill in all fields!');
        return;
    }
    
    // Show success message
    alert(`Thank you, ${name}! Your message has been received.\nWe'll contact you at ${email} soon.`);
    
    // Log to console
    console.log('Form submitted:', {
        name,
        email,
        message,
        timestamp: new Date().toLocaleString()
    });
    
    // Reset form
    form.reset();
    
    // Scroll to top
    window.scrollTo({ top: 0, behavior: 'smooth' });
}

// Navigation smooth scrolling enhancement
document.addEventListener('DOMContentLoaded', function() {
    const navLinks = document.querySelectorAll('.nav-links a');
    
    navLinks.forEach(link => {
        link.addEventListener('click', function(e) {
            const href = this.getAttribute('href');
            if (href.startsWith('#')) {
                e.preventDefault();
                const target = document.querySelector(href);
                if (target) {
                    target.scrollIntoView({ behavior: 'smooth', block: 'start' });
                }
            }
        });
    });
    
    // Log application info
    console.log('Java 21 Web Application loaded successfully!');
    console.log('Build Tool: Maven 3.9.11');
    console.log('Java Version: 21.0.7 LTS');
    console.log('Page Load Time: ' + new Date().toLocaleTimeString());
});

// Add scroll spy effect to navbar
window.addEventListener('scroll', function() {
    const sections = document.querySelectorAll('section');
    const navLinks = document.querySelectorAll('.nav-links a');
    
    let current = '';
    
    sections.forEach(section => {
        const sectionTop = section.offsetTop;
        const sectionHeight = section.clientHeight;
        if (pageYOffset >= sectionTop - 200) {
            current = section.getAttribute('id');
        }
    });
    
    navLinks.forEach(link => {
        link.classList.remove('active');
        if (link.getAttribute('href') === `#${current}`) {
            link.classList.add('active');
        }
    });
});

// Add more interactive features
function showJavaInfo() {
    const info = {
        javaVersion: '21.0.7 LTS',
        vendor: 'Eclipse Adoptium',
        buildTool: 'Maven 3.9.11',
        packaging: 'WAR (Web Application Archive)',
        runtime: new Date().toLocaleString()
    };
    
    console.table(info);
    return info;
}

// Initialize on page load
window.addEventListener('load', function() {
    showJavaInfo();
    console.log('%c✅ Java 21 Web Application Ready', 'color: #28a745; font-size: 16px; font-weight: bold;');
});
