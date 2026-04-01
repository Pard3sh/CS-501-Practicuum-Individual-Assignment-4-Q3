# Individual Assignment 4 – Q3: Polyline and Polygon (Compose + Google Maps)

This app demonstrates drawing and interacting with a hiking trail (polyline) and a park area (polygon)

## Features

- Displays a **Google Map** centered on a fixed outdoor location.
- Draws a **polyline** representing a hiking trail using a sequence of `LatLng` points.
- Draws a **polygon** representing a park or area of interest using four corner `LatLng` points.
- Lets the user **customize the color and width** of:
  - the trail polyline,
  - the polygon’s border, and
  - the polygon’s fill color.
- Adds **click listeners** on both the polyline and polygon:
  - tapping the trail shows information about the hiking route,
  - tapping the polygon shows information about the highlighted area.
- Displays the current info text at the top of the screen so users can see what they just tapped.


## Demo

[q3-demo-short.webm](https://github.com/user-attachments/assets/4d555aec-a58f-4b99-897a-964db98dda71)

## Use of AI

AI assistance (Perplexity, powered by GPT‑5.1) was used to:

- Outline the overall structure for a **Compose + Google Maps** solution using the Maps Compose library.
- Provide example patterns for:
  - defining fixed `LatLng` paths for polylines and polygons,
  - setting the `cameraPositionState`,
  - and wiring up `clickable` overlays with `onClick` handlers.

One suggested change from the AI was **rejected**: it temporarily proposed switching the app to an XML layout using an OpenStreetMap/osmdroid `MapView`. This was discarded
