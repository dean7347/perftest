import http from 'k6/http';

// 3000명 동시 요청
export let options = {
    scenarios: {
        default: {
            executor: 'per-vu-iterations',
            vus: 30000,
            iterations: 1,
        },
    },
};

// 시작 전 1번
export function setup() {
    console.log('start test');
}

// 실제 부하
export default function () {
    http.get('http://localhost:8080/test');
}

// 끝나고 1번
export function teardown() {
    let res = http.get('http://localhost:8080/number');
    console.log('count = ' + res.body);

    http.post('http://localhost:8080/initialize');
}