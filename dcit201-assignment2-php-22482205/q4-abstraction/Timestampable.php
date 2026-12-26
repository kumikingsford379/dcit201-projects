<?php
// Name: Kumi Kingsford
// Student ID: 22482205
// Question 4: Abstraction

declare(strict_types=1);

trait Timestampable {
    public function stamp(string $date): string {
        return "Generated on $date";
    }
}
