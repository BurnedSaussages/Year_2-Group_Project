const video = document.getElementById("vid");
const canvas = document.querySelector(".canvas");
const submit = document.getElementById("submit");

navigator.mediaDevices.getUserMedia({video: true})//streams your camera into "video"
    .then((stream) => {
        video.srcObject = stream;
        video.addEventListener("loadedmetadata", () => {
            video.play();
        });
    })
    .catch(alert);

function submitForm() {
    video.classList.toggle("effect") // makes a fancy camera dim
    setTimeout(() => video.classList.toggle("effect"), 400); //lets you see fancy camera dim
    canvas.getContext("2d").drawImage(video, 0, 0, canvas.width, canvas.height) // canvas copies what is in the video at that moment
    document.getElementById("input").value = canvas.toDataURL("image/png"); // turns the canvas into an image/png url to transport data
    submit.click() // clicks the invisible button to submit the form and run a post
}
