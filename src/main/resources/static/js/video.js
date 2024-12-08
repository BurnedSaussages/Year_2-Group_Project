const video = document.getElementById("vid");
const canvas = document.querySelector(".canvas");
const submit = document.getElementById("submit");
const input = document.getElementById("input");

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
    const ctx = canvas.getContext("2d");
    ctx.drawImage(video, 0, 0, canvas.width, canvas.height);
    const imageData = ctx.getImageData(0, 0, canvas.width, canvas.height);
    if(jsQR(imageData.data, imageData.width, imageData.height)) {
        QRCode.toDataURL(jsQR(imageData.data, imageData.width, imageData.height).data, function (err, url) {
            QRDetection(url);
        });
    }
    setTimeout(startQRDetection, 500);
}
function QRDetection(url) {
    let imageData = url
    let encodedImageData = encodeURIComponent(imageData); // turns the canvas into an image/png url to transport data
    let csrfToken = document.getElementById("csrf").textContent;
    let data = "_csrf=" + csrfToken + "&image_data=" + encodedImageData;
    $.ajax({
        url: '/staff/scannedQRAjax',
        data: data,
        processData: false,
        type: 'POST',
        success: function (response) {
            if (!response.includes("<h1>No QR Code found</h1>")) {
                input.value = imageData;
                submit.click();
            }
        }
    });
}