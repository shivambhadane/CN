# RIP v2 Packet Tracer Project

## Main idea

RIPv2 lets routers share routes automatically. It chooses routes by hop count. A route with fewer router hops is preferred; 16 hops means the destination is unreachable.

## This topology

The Packet Tracer file has three routers, switches, and end devices. The LANs are `192.168.1.0/24` through `192.168.5.0/24`; router-to-router links use `192.168.4.0/24` and `192.168.5.0/24` in this project. See the `.pkt` file and topology image for the exact connections.

## How to open and check it

1. Open [RIP-Configuration.pkt](RIP-Configuration.pkt) in Cisco Packet Tracer.
2. Inspect a router's configuration and routing table with:

   ```text
   show ip interface brief
   show ip protocols
   show ip route
   ```

3. From a PC in the first LAN, ping a PC in the third LAN. A successful reply shows that the routers learned a path.

## What to explain in your manual

Draw the topology and label the LANs. State that RIPv2 is a distance-vector protocol, uses hop count, and sends routing updates. Record one route marked `R` from `show ip route` and the ping result.

## Project references

- [Topology diagram](topology.jpeg)
- [Router 1 configuration](R1-config.jpeg)
- [Router 2 configuration](R2-config.jpeg)
- [Router 3 configuration](R3-config.jpeg)
- [Ping verification](ping-verification.jpeg)

For the complete exam explanation and sample configuration, see [Practical 10 — RIP Routing](../README.md).
