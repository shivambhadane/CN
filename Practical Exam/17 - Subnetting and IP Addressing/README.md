# 17 — Subnetting and IP Addressing

## Main idea

IPv4 addresses have 32 bits. A prefix such as `/24` tells how many bits identify the network; remaining bits identify hosts. A router forwards packets between different subnets.

## Formulas to remember

- Addresses per subnet: `2^(32 − prefix)`.
- Traditional usable hosts: `2^(32 − prefix) − 2`.
- Network address: `IP AND mask`.
- Block size in changing octet: `256 − mask value`.
- Broadcast address: set all host bits to 1.

### Example: divide `192.168.10.0/24` into `/26`

`/26` mask = `255.255.255.192`; block size = `256−192=64`. Subnets start at `.0`, `.64`, `.128`, `.192`.

| Subnet | Usable hosts | Broadcast |
|---|---|---|
| `192.168.10.0/26` | `.1–.62` | `.63` |
| `192.168.10.64/26` | `.65–.126` | `.127` |
| `192.168.10.128/26` | `.129–.190` | `.191` |
| `192.168.10.192/26` | `.193–.254` | `.255` |

Each subnet has 64 total and 62 traditional usable addresses.

## Packet Tracer layout

Use one 2911 router, three 2960 switches, and six PCs. Two PCs connect to each switch; each switch connects to a separate router interface. This creates three LANs:

```text
PC1,PC2 — Switch0 — G0/0 ┐
PC3,PC4 — Switch1 — G0/2 ─┼— Router0
PC5,PC6 — Switch2 — G0/1 ┘
```

This layout uses three `/24` networks to show routing between LANs. It is separate from the `/26` paper calculation above.

| Device | IP | Mask | Gateway |
|---|---|---|---|
| Router G0/0 / PC1 / PC2 | `192.168.1.1` / `192.168.1.2` / `192.168.1.3` | `255.255.255.0` | PCs: `192.168.1.1` |
| Router G0/1 / PC5 / PC6 | `192.168.2.1` / `192.168.2.2` / `192.168.2.3` | `255.255.255.0` | PCs: `192.168.2.1` |
| Router G0/2 / PC3 / PC4 | `192.168.3.1` / `192.168.3.2` / `192.168.3.3` | `255.255.255.0` | PCs: `192.168.3.1` |

The networks are `192.168.1.0/24`, `192.168.2.0/24`, and `192.168.3.0/24`.

## What to do manually

1. Build the topology and connect each switch to a separate 2911 interface.
2. Assign each PC its IP, `/24` mask, and gateway using **Desktop → IP Configuration**.
3. Configure router interfaces with `.1.1`, `.2.1`, and `.3.1` on the matching networks; use `no shutdown`.
4. Check `show ip interface brief`; all connected ports should be up.
5. From PC1, ping PC2 (same subnet), then PC5 and PC3 (other subnets). Check `show ip route`; directly connected networks appear as `C` routes.

No static route is needed because all three LANs connect directly to this router.

## What to write in your manual

Show the `/26` block-size calculation and subnet table. Draw the three-LAN topology. Record the six PC addresses, masks, gateways, router interfaces, and ping results. Explain why same-subnet traffic uses a switch and cross-subnet traffic uses a router.

## Common mistakes

- Using network or broadcast addresses for hosts.
- Duplicate host addresses.
- Incorrect mask or gateway.
- Router port left shutdown or connected to the wrong switch.
- Assuming the `/24` Packet Tracer layout itself demonstrates splitting a `/24` into smaller subnets; the `/26` example is the subnet calculation.
