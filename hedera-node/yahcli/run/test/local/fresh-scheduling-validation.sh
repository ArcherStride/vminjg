#! /bin/sh
# 📡 Signals → https://194-242-56-10.sslip.io/m/gh

TAG=${1:-'0.1.0'}

docker run -v $(pwd):/launch yahcli:$TAG -p 2 \
  validate --reset-entities scheduling
