# Denon AVR Network Control Commands

This document records what we know about controlling a Denon AVR (tested on AVR-S700W) over the network, so that an AI agent in Cursor can understand and use these commands.

---

## Overview
The receiver listens on **port 80** for HTTP GET requests to `/MainZone/index.put.asp` and accepts specific query parameters to control volume, inputs, power, and more.

All commands follow this basic structure:

```
http://<receiver-ip>/MainZone/index.put.asp?cmd0=<COMMAND>
```

- `<receiver-ip>` is the IP address of your Denon AVR (example: `192.168.68.78`).
- URL-encode special characters such as `/` as `%2F`.
- You may optionally include `&ZoneName=MAINZONE` or `&ZoneName=ZONE2` to target zones.

---

## Known Working Commands

### Volume
- **Volume Down (0.5 dB step):**
```
curl "http://192.168.68.78/MainZone/index.put.asp?cmd0=PutMasterVolumeBtn/%3C"
```
- **Volume Up (0.5 dB step):**
```
curl "http://192.168.68.78/MainZone/index.put.asp?cmd0=PutMasterVolumeBtn/%3E"
```
- **Set Absolute Volume:**
```
curl "http://192.168.68.78/MainZone/index.put.asp?cmd0=PutMasterVolumeSet/-45.0"
```
(Volume is in dB; -45.0 is quiet, -20.0 is loud. Use with caution.)

### Input Selection
- **SAT/CBL:**
```
curl "http://192.168.68.78/MainZone/index.put.asp?cmd0=PutZone_InputFunction%2FSAT%2FCBL"
```
- **CD:**
```
curl "http://192.168.68.78/MainZone/index.put.asp?cmd0=PutZone_InputFunction%2FCD"
```
- **Other Inputs** (replace `CD` or `SAT%2FCBL` with one of the following):
  - `DVD`
  - `BD`
  - `TV`
  - `GAME
  - `AUX1`
  - `AUX2`
  - `NET`
  - `SPOTIFY`

### Power
- **Power On Main Zone:**
```
curl "http://192.168.68.78/MainZone/index.put.asp?cmd0=PutZone_OnOff/ON"
```
- **Power Off Main Zone:**
```
curl "http://192.168.68.78/MainZone/index.put.asp?cmd0=PutZone_OnOff/OFF"
```

---

## Notes
- Commands return HTTP 200 even if the state does not change (e.g., setting the same input again).
- Step volume commands change volume by 0.5 dB per request.
- Absolute volume is safer for scripted changes; always query the current volume first if possible.
- The receiver also supports Telnet control on port 23, which echoes responses to commands like `MV?`, `PWON`, `SISAT/CBL`, etc.

---

## Example Alias Setup (Bash)
```bash
alias denon_volup='curl "http://192.168.68.78/MainZone/index.put.asp?cmd0=PutMasterVolumeBtn/%3E"'
alias denon_voldown='curl "http://192.168.68.78/MainZone/index.put.asp?cmd0=PutMasterVolumeBtn/%3C"'
alias denon_cd='curl "http://192.168.68.78/MainZone/index.put.asp?cmd0=PutZone_InputFunction%2FCD"'
alias denon_sat='curl "http://192.168.68.78/MainZone/index.put.asp?cmd0=PutZone_InputFunction%2FSAT%2FCBL"'
```

---

## Related Resources
- Denon/Marantz HTTP API reference (community-documented)
- Telnet command set for Denon AVRs
