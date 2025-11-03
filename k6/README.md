# k6 Load Driver

## Prerequisites

Install Grafana k6 load testing tool: https://grafana.com/docs/k6/latest/set-up/install-k6/

## Run Load Driver

To generate load to the endpoints defined in `stress-test.js` execute the following:

Stress test
`````shell
k6 run --insecure-skip-tls-verify stress-test.js
`````
