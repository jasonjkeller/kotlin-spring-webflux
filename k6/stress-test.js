import http from 'k6/http';
import { sleep } from 'k6';

export const options = {
    // Key configurations for Stress in this section
    stages: [
        { duration: '5m', target: 2000 }, // traffic ramp-up from 1 to a higher 200 users over 10 minutes.
        { duration: '480m', target: 2000 }, // stay at higher 200 users for 30 minutes
        { duration: '5m', target: 0 }, // ramp-down to 0 users
    ],
};

export default () => {
    const payload = JSON.stringify({
        email: 'aaa',
        password: 'bbb',
    });

    const params = {
        headers: {
            'Content-Type': 'application/json',
        },
    };

    // ReproController
    http.get('http://localhost:8080/api/hello?name=Bob');
    http.get('http://localhost:8080/api/reactive/hello?name=Bob');
    http.get('http://localhost:8080/api/stream?count=3');
    http.post('http://localhost:8080/api/echo', payload, params);
    http.get('http://localhost:8080/api/repro/success');
    http.get('http://localhost:8080/api/repro/hello');

    // HealthController
    http.get('http://localhost:8080/health');
    http.get('http://localhost:8080/health/reactive');

    // sleep(1);
};