window.onload = function() {
    const alertMessage = document.getElementById("alertMessage");
    if (alertMessage && alertMessage.textContent.trim() !== "") {
        alert(alertMessage.textContent);
    }
};