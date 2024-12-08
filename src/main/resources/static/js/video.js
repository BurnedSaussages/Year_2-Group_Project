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
    const ctx = canvas.getContext("2d");
    ctx.drawImage(video, 0, 0, canvas.width, canvas.height);
    const imageData = ctx.getImageData(0, 0, canvas.width, canvas.height);
    if(jsQR(imageData.data, imageData.width, imageData.height)) {
        console.log("scanning")
        QRDetection();
    }
    setTimeout(startQRDetection, 1000);

}
function QRDetection() {
    canvas.getContext("2d").drawImage(video, 0, 0, canvas.width, canvas.height) // canvas copies what is in the video at that moment
    let imageData = canvas.toDataURL("image/png")
    let encodedImageData = encodeURIComponent(imageData); // turns the canvas into an image/png url to transport data
    let csrfToken = document.getElementById("csrf").textContent;
    let url = '/staff/scannedQRAjax';
    $.ajax({
        url: url,
        data: "_csrf=" + csrfToken + "&image_data=" + encodedImageData,
        processData: false,
        type: 'POST',
        success: function (response) {
            console.log(response)
            if (!response.includes("<h1>No QR Code found</h1>")) {
                document.getElementById("input").value = imageData;
                if (document.getElementById("submit")) {
                    console.log("success")
                    submit.click()
                }
            }
        }
    });
}
