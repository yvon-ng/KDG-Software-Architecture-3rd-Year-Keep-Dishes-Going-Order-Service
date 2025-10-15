import type {OpeningHour} from "./OpeningHours.ts";

export interface Restaurant {
    id: number
    name: string
    openingHours: OpeningHour[]
}

