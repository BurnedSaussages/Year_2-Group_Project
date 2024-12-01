const video = document.getElementById("vid");
const canvas = document.querySelector(".canvas");
const submit = document.getElementById("submit");

navigator.mediaDevices.getUserMedia({video: true})//streams your camera into "video"
    .then((stream) => {
        video.srcObject = stream;
        video.addEventListener("loadedmetadata", () => {
            video.play();
            startQRDetection();
        });
    })
    .catch(alert);
function startQRDetection() {
    canvas.getContext("2d").drawImage(video, 0, 0, canvas.width, canvas.height) // canvas copies what is in the video at that moment
    let imageData = canvas.toDataURL("image/png")
    let encodedImageData = encodeURIComponent(imageData); // turns the canvas into an image/png url to transport data
    let csrfToken = document.getElementById("csrf").textContent;
    let url = '/staff/scannedQR';
    $.ajax({
        url: url,
        data: "_csrf=" + csrfToken + "&image_data=" + encodedImageData,
        processData: false,
        type: 'POST',
        success: function (response) {
            if (response.includes("<h1>Successful Scan</h1>")) {
                document.getElementById("input").value = imageData;
                if (document.getElementById("submit")) {
                    submit.click();
                    submit.delete();
                }
            }
        }
    });
    setTimeout(startQRDetection, 1000);
}