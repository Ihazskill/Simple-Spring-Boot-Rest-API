function createLinks(list) {
    // Remove any existing navigation
    const existing = document.getElementById('team-list-nav');
    if (existing) {
        existing.remove();
    }

    // Create the list container
    const linkList = document.createElement('ul');
    linkList.className = 'team-links';
    linkList.id = 'team-list-nav';
    document.body.append(linkList);

    // Create one item per team
    list.forEach(team => {
        const li = document.createElement('li');
        li.style.backgroundColor = team.primary;

        const a = document.createElement('a');
        a.href = team.url;
        a.textContent = team.name;
        a.style.color = team.secondary;
        a.style.fontWeight = 700;

        const span = document.createElement('span');
        span.textContent = '[copy]';
        
        // This is required so we know what to copy when clicked
        span.dataset.url = team.url;

        li.append(a);
        li.append(' ');
        li.append(span);
        linkList.append(li);
    });

    // Add click handlers to all copy buttons
    document.querySelectorAll('.team-links span').forEach(span => {
        span.addEventListener('click', (e) => {
            e.preventDefault();
            const url = span.dataset.url;
            
            if (url) {
                navigator.clipboard.writeText(url)
                    .then(() => {
                        // Optional: show success feedback
                        const original = span.textContent;
                        span.textContent = '[copied]';
                        setTimeout(() => {
                            span.textContent = original;
                        }, 1200);
                    })
                    .catch(err => {
                        console.error("Clipboard failed:", err);
                        span.textContent = '[error]';
                    });
            }
        });
    });
}

createLinks()