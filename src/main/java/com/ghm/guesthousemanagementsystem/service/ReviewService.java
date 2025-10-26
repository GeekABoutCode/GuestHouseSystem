package com.ghm.guesthousemanagementsystem.service;

import com.ghm.guesthousemanagementsystem.dto.review.ReviewRequestDTO;
import com.ghm.guesthousemanagementsystem.dto.review.ReviewResponseDTO;

import java.util.List;
import java.util.UUID;

public interface ReviewService {

    // ====================== ADMIN METHODS ======================
    List<ReviewResponseDTO> getAllReviews();
    List<ReviewResponseDTO> getReviewsByPropertyId(UUID propertyId);
    ReviewResponseDTO getReviewByReferenceId(String referenceId);
    List<ReviewResponseDTO> searchReviewsByGuestName(String guestName);
    void deleteReviewByReferenceId(String referenceId);

    // ====================== GUEST METHODS ======================
    ReviewResponseDTO createReview(ReviewRequestDTO reviewRequestDTO);
    ReviewResponseDTO getMyReviewByReferenceId(String referenceId);
    ReviewResponseDTO updateMyReviewByReferenceId(String referenceId, ReviewRequestDTO requestDTO);
    void deleteMyReviewByReferenceId(String referenceId);

    // ====================== PROPERTY RATING METHODS ======================
    PropertyRatingResponse getPropertyRating(UUID propertyId);
    PropertyRatingResponse getPropertyRatingByBookingReferenceId(String referenceId);
    List<PropertyRatingResponse> getAllPropertyRatings();
    ReviewStatistics getReviewStatistics();

    // ====================== INNER CLASSES ======================
    class ReviewStatistics {
        private final int totalReviews;
        private final double averageRating;
        private final long fiveStar;
        private final long fourStar;
        private final long threeStar;
        private final long twoStar;
        private final long oneStar;

        public ReviewStatistics(int totalReviews, double averageRating, long fiveStar,
                                long fourStar, long threeStar, long twoStar, long oneStar) {
            this.totalReviews = totalReviews;
            this.averageRating = averageRating;
            this.fiveStar = fiveStar;
            this.fourStar = fourStar;
            this.threeStar = threeStar;
            this.twoStar = twoStar;
            this.oneStar = oneStar;
        }

        public int getTotalReviews() { return totalReviews; }
        public double getAverageRating() { return averageRating; }
        public long getFiveStar() { return fiveStar; }
        public long getFourStar() { return fourStar; }
        public long getThreeStar() { return threeStar; }
        public long getTwoStar() { return twoStar; }
        public long getOneStar() { return oneStar; }
    }

    class PropertyRatingResponse {
        private final UUID propertyId;
        private final double averageRating;
        private final long totalReviews;
        private final long fiveStar;
        private final long fourStar;
        private final long threeStar;
        private final long twoStar;
        private final long oneStar;

        public PropertyRatingResponse(UUID propertyId, double averageRating, long totalReviews,
                                      long fiveStar, long fourStar, long threeStar, long twoStar, long oneStar) {
            this.propertyId = propertyId;
            this.averageRating = averageRating;
            this.totalReviews = totalReviews;
            this.fiveStar = fiveStar;
            this.fourStar = fourStar;
            this.threeStar = threeStar;
            this.twoStar = twoStar;
            this.oneStar = oneStar;
        }

        public UUID getPropertyId() { return propertyId; }
        public double getAverageRating() { return averageRating; }
        public long getTotalReviews() { return totalReviews; }
        public long getFiveStar() { return fiveStar; }
        public long getFourStar() { return fourStar; }
        public long getThreeStar() { return threeStar; }
        public long getTwoStar() { return twoStar; }
        public long getOneStar() { return oneStar; }
    }
}