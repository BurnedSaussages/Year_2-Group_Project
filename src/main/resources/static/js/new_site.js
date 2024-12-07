function check_content(){
    let error = document.getElementById('error');
    let errorContainer = document.getElementById('error-container');
    if (errorContainer.innerHTML.length > 0){
        errorContainer.style.display = "block";
    } else{
        errorContainer.style.display = "none";
    }
}

check_content();