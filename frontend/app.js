const button = document.getElementById("shortenBtn");

button.addEventListener("click", () => {

    const input = document.getElementById("urlInput");

    const url = input.value.trim();

    if (url === "") {

        alert("Please enter a URL");

        return;
    }

    const fakeShortUrl = "http://localhost:8080/abc123";

    const result = document.getElementById("result");

    const shortUrl = document.getElementById("shortUrl");

    shortUrl.textContent = fakeShortUrl;

    shortUrl.href = fakeShortUrl;

    result.classList.remove("hidden");

});