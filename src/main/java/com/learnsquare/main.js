let api = "http://10.34.246.79:4040/fruits";

async function dataLog() {
    let res = await fetch(api, {
        method: "POST"
    });``

    let data = await res.json();

    console.log(data);

    document.getElementById("result").innerText = JSON.stringify(data, null, 2);
}

// dataLog()