const button = document.getElementById("shortenBtn");

button.addEventListener("click", async () => {
    const input = document.getElementById("urlInput");
    const url = input.value.trim();

    if (url === "") {
        alert("Please enter a URL");
        return;
    }

    try {
        const response = await fetch("http://localhost:8080/api/urls/shorten", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({ originalUrl: url })
        });

        if (!response.ok) {
            const body = await response.text();
            throw new Error(`Server returned ${response.status}: ${body}`);
        }

        const data = await response.json();
        const shortUrl = data.shortUrl;

        const result = document.getElementById("result");
        const shortUrlLink = document.getElementById("shortUrl");

        shortUrlLink.textContent = shortUrl;
        shortUrlLink.href = shortUrl;

        result.classList.remove("hidden");
    } catch (error) {
        console.error("Failed to shorten URL:", error);
        alert("Unable to shorten URL. Check the backend is running and the URL is valid.");
    }
});