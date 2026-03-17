import http from 'k6/http';

export default function () {
    let res = http.get('http://localhost:8080/number');
    console.log('count = ' + res.body);

    http.post('http://localhost:8080/initialize');
}