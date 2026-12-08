# 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
FROM eclipse-temurin:25-jdk

RUN mkdir -p /launch /opt/bin

COPY assets/yahcli.jar /opt/bin
COPY assets/screened-launch.sh /opt/bin

WORKDIR /launch

ENTRYPOINT ["/opt/bin/screened-launch.sh"]
