const video = document.getElementById("vid");
const canvas = document.querySelector(".canvas");
const submit = document.getElementById("submit");
const input = document.getElementById("input");

navigator.mediaDevices.getUserMedia({video: true})//streams your camera into "video"
    .then((stream) => {
        video.srcObject = stream;
        video.addEventListener("loadedmetadata", () => {
            video.play(); //starts a video
            startQRDetection(); //starts checking if a qr code is visible
        });
    })
    .catch(alert);
function startQRDetection() {
    const ctx = canvas.getContext("2d"); //copies what is on the video
    ctx.drawImage(video, 0, 0, canvas.width, canvas.height);
    const imageData = ctx.getImageData(0, 0, canvas.width, canvas.height);
    if(jsQR(imageData.data, imageData.width, imageData.height)) { //checks if the data  in the image has a qr code
        QRCode.toDataURL(jsQR(imageData.data, imageData.width, imageData.height).data, function (err, url) {
            QRDetection(url); // uses the data to generate text and in turn generate a new qr code with no noise, then sends it to be scanned
        });
    }
    setTimeout(startQRDetection, 500); //waits half a second then scans again
}
function QRDetection(imageData) {
    let encodedImageData = encodeURIComponent(imageData); // turns the canvas into an image/png url to transport data
    let csrfToken = document.getElementById("csrf").textContent;
    let data = "_csrf=" + csrfToken + "&image_data=" + encodedImageData;
    $.ajax({ //ajax tests if there is a scannable qr code in the image
        url: '/staff/scannedQRAjax',
        data: data,
        processData: false,
        type: 'POST',
        success: function (response) {
            if (!response.includes("<h1>No QR Code found</h1>")) { // if the image stores a scannable qrcode then it will submit a form
                input.value = imageData;
                submit.click();

            }
        }
    });
}