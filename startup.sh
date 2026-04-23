#!/bin/bash
# Startup script for SendIt Order Management System
# This script helps set up and run the application

set -e  # Exit on error

echo "======================================"
echo "SendIt - Order Management System"
echo "Startup Helper Script"
echo "======================================"
echo ""

# Colors for output
GREEN='\033[0;32m'
BLUE='\033[0;34m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# Check prerequisites
echo -e "${BLUE}[1/5]${NC} Checking prerequisites..."

# Check Java
if ! command -v java &> /dev/null; then
    echo -e "${YELLOW}✗ Java is not installed${NC}"
    echo "Please install Java 21 or higher"
    exit 1
fi
JAVA_VERSION=$(java -version 2>&1 | head -1)
echo -e "${GREEN}✓ Java found: ${JAVA_VERSION}${NC}"

# Check Maven
if ! command -v mvn &> /dev/null; then
    echo -e "${YELLOW}✗ Maven is not installed${NC}"
    echo "Please install Maven 3.8.0 or higher"
    exit 1
fi
echo -e "${GREEN}✓ Maven found${NC}"

# Check MySQL
if ! command -v mysql &> /dev/null; then
    echo -e "${YELLOW}⚠ MySQL CLI not found, but database might still be accessible${NC}"
else
    echo -e "${GREEN}✓ MySQL CLI found${NC}"
fi

echo ""
echo -e "${BLUE}[2/5]${NC} Building project..."
mvn clean package -DskipTests -q
echo -e "${GREEN}✓ Build successful${NC}"

echo ""
echo -e "${BLUE}[3/5]${NC} Starting application..."
echo -e "${YELLOW}Note: Update application.properties with your MySQL credentials if needed${NC}"
echo ""

# Start the application
mvn spring-boot:run

# If we get here, the app stopped
echo ""
echo -e "${GREEN}Application stopped gracefully${NC}"

