import http from 'k6/http';

export let options = {
    vus: 1,
    iterations: 10,
};


export default function () {
    let res = http.get('http://localhost:8080/virtualIO');

    console.log('result = ' + res.body);
}