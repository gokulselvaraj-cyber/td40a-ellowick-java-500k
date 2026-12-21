-- Schema for Vantersea (airline). Fictional test data.
CREATE TABLE vts_flight (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  flight_no VARCHAR(32) NOT NULL,
  pax_count INTEGER NOT NULL,
  planned_block_min INTEGER NOT NULL,
  fare_class VARCHAR(16) NOT NULL
);

CREATE TABLE vts_rotation (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  rotation_id VARCHAR(32) NOT NULL,
  leg_count INTEGER NOT NULL,
  tail_swap_allowed SMALLINT NOT NULL
);

CREATE TABLE vts_aircraft (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  tail_number VARCHAR(32) NOT NULL,
  max_takeoff_kg INTEGER NOT NULL,
  seat_count INTEGER NOT NULL
);

CREATE TABLE vts_gate_assignment (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  gate_code VARCHAR(32) NOT NULL,
  buffer_min INTEGER NOT NULL,
  remote SMALLINT NOT NULL
);

CREATE TABLE vts_delay_event (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  delay_min INTEGER NOT NULL,
  reason_code VARCHAR(32) NOT NULL,
  compensation_due BIGINT NOT NULL
);

CREATE TABLE vts_slot_request (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  slot_window_min INTEGER NOT NULL,
  airport_code VARCHAR(32) NOT NULL,
  priority INTEGER NOT NULL
);

CREATE TABLE vts_crew_pairing (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  pairing_id VARCHAR(32) NOT NULL,
  duty_min INTEGER NOT NULL,
  layover_hours DECIMAL(12,4) NOT NULL
);

CREATE TABLE vts_crew_member (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  employee_no VARCHAR(32) NOT NULL,
  seniority INTEGER NOT NULL,
  medical_expiry_day INTEGER NOT NULL
);

CREATE TABLE vts_duty_roster (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  roster_month INTEGER NOT NULL,
  block_hours DECIMAL(12,4) NOT NULL,
  reserve_days INTEGER NOT NULL
);

CREATE TABLE vts_training_record (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  course_code VARCHAR(32) NOT NULL,
  pass_mark INTEGER NOT NULL,
  valid_days INTEGER NOT NULL
);

CREATE TABLE vts_rest_period (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  rest_min INTEGER NOT NULL,
  minimum_rest_min INTEGER NOT NULL,
  home_base VARCHAR(32) NOT NULL
);

CREATE TABLE vts_crew_swap (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  swap_fee BIGINT NOT NULL,
  notice INTEGER NOT NULL,
  bid_points INTEGER NOT NULL
);

CREATE TABLE vts_baggage_item (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  tag_number VARCHAR(32) NOT NULL,
  weight_kg DECIMAL(12,4) NOT NULL,
  oversize SMALLINT NOT NULL
);

CREATE TABLE vts_claim_ticket (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  claim_ref VARCHAR(32) NOT NULL,
  item_count INTEGER NOT NULL,
  declared_value BIGINT NOT NULL
);

CREATE TABLE vts_container (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  uld_code VARCHAR(32) NOT NULL,
  tare_kg INTEGER NOT NULL,
  fill_percent INTEGER NOT NULL
);

CREATE TABLE vts_transfer_bag (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  connect_min INTEGER NOT NULL,
  inbound_flight VARCHAR(32) NOT NULL,
  priority INTEGER NOT NULL
);

CREATE TABLE vts_lost_report (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  lost_days INTEGER NOT NULL,
  value_claim BIGINT NOT NULL,
  description VARCHAR(200) NOT NULL
);

CREATE TABLE vts_screening_scan (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  alarm_count INTEGER NOT NULL,
  scan_ms INTEGER NOT NULL,
  lane INTEGER NOT NULL
);

CREATE TABLE vts_turnaround_task (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  task_code VARCHAR(32) NOT NULL,
  target_min INTEGER NOT NULL,
  crew_needed INTEGER NOT NULL
);

CREATE TABLE vts_fuel_order (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  uplift_litres INTEGER NOT NULL,
  density DECIMAL(12,4) NOT NULL,
  truck_id VARCHAR(32) NOT NULL
);

CREATE TABLE vts_catering_order (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  meal_count INTEGER NOT NULL,
  special_meals INTEGER NOT NULL,
  trolleys INTEGER NOT NULL
);

CREATE TABLE vts_deicing_job (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  fluid_litres INTEGER NOT NULL,
  outside_temp_c INTEGER NOT NULL,
  holdover_min INTEGER NOT NULL
);

CREATE TABLE vts_pushback_request (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  push_delay_sec INTEGER NOT NULL,
  towbar_free SMALLINT NOT NULL,
  heading_deg INTEGER NOT NULL
);

CREATE TABLE vts_ground_vehicle (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  vehicle_no VARCHAR(32) NOT NULL,
  service_hours INTEGER NOT NULL,
  fuel_percent INTEGER NOT NULL
);

CREATE TABLE vts_frequent_flyer (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  member_no VARCHAR(32) NOT NULL,
  miles_balance INTEGER NOT NULL,
  tier_points INTEGER NOT NULL
);

CREATE TABLE vts_mileage_accrual (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  flown_miles INTEGER NOT NULL,
  bonus_percent INTEGER NOT NULL,
  cabin VARCHAR(16) NOT NULL
);

CREATE TABLE vts_award_redemption (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  miles_spent INTEGER NOT NULL,
  surcharge_fee BIGINT NOT NULL,
  partner SMALLINT NOT NULL
);

CREATE TABLE vts_tier_review (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  segments INTEGER NOT NULL,
  qualifying_spend BIGINT NOT NULL,
  review_day INTEGER NOT NULL
);

CREATE TABLE vts_partner_credit (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  partner_code VARCHAR(32) NOT NULL,
  credit_miles INTEGER NOT NULL,
  fee_rate DECIMAL(12,4) NOT NULL
);

CREATE TABLE vts_member_benefit (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  benefit_code VARCHAR(32) NOT NULL,
  uses_left INTEGER NOT NULL,
  expiry_day INTEGER NOT NULL
);

CREATE TABLE vts_booking (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  record_locator VARCHAR(32) NOT NULL,
  passengers INTEGER NOT NULL,
  fare_total BIGINT NOT NULL
);

CREATE TABLE vts_fare_quote (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  base_fare BIGINT NOT NULL,
  tax_percent INTEGER NOT NULL,
  advance_days INTEGER NOT NULL
);

CREATE TABLE vts_e_ticket (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  ticket_no VARCHAR(32) NOT NULL,
  coupon_count INTEGER NOT NULL,
  refundable SMALLINT NOT NULL
);

CREATE TABLE vts_seat_map (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  row_count INTEGER NOT NULL,
  blocked_seats INTEGER NOT NULL,
  layout VARCHAR(16) NOT NULL
);

CREATE TABLE vts_ancillary_sale (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  item_code VARCHAR(32) NOT NULL,
  price BIGINT NOT NULL,
  quantity INTEGER NOT NULL
);

CREATE TABLE vts_group_contract (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  headcount INTEGER NOT NULL,
  deposit_due BIGINT NOT NULL,
  release_day INTEGER NOT NULL
);

CREATE TABLE vts_work_package (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  package_no VARCHAR(32) NOT NULL,
  man_hours DECIMAL(12,4) NOT NULL,
  critical SMALLINT NOT NULL
);

CREATE TABLE vts_defect_report (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  ata_chapter INTEGER NOT NULL,
  severity INTEGER NOT NULL,
  recurrence INTEGER NOT NULL
);

CREATE TABLE vts_component_fit (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  part_no VARCHAR(32) NOT NULL,
  cycles_used INTEGER NOT NULL,
  cycle_limit INTEGER NOT NULL
);

CREATE TABLE vts_engine_run (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  egt_margin DECIMAL(12,4) NOT NULL,
  fuel_flow DECIMAL(12,4) NOT NULL,
  vibration DECIMAL(12,4) NOT NULL
);

CREATE TABLE vts_airworthiness_check (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  check_type VARCHAR(16) NOT NULL,
  interval_hours INTEGER NOT NULL,
  overrun_hours INTEGER NOT NULL
);

CREATE TABLE vts_hangar_slot (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  bay_no INTEGER NOT NULL,
  dock_hours INTEGER NOT NULL,
  power_cart SMALLINT NOT NULL
);

CREATE TABLE vts_flight_plan (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  route_code VARCHAR(32) NOT NULL,
  alternates INTEGER NOT NULL,
  trip_fuel_kg INTEGER NOT NULL
);

CREATE TABLE vts_weather_brief (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  visibility_m INTEGER NOT NULL,
  crosswind_kt INTEGER NOT NULL,
  station VARCHAR(32) NOT NULL
);

CREATE TABLE vts_airspace_notice (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  notice_no VARCHAR(32) NOT NULL,
  radius_nm INTEGER NOT NULL,
  active_day INTEGER NOT NULL
);

CREATE TABLE vts_diversion_case (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  extra_minutes INTEGER NOT NULL,
  hotel_beds INTEGER NOT NULL,
  extra_cost BIGINT NOT NULL
);

CREATE TABLE vts_slot_swap (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  given_min INTEGER NOT NULL,
  gained_min INTEGER NOT NULL,
  mutual SMALLINT NOT NULL
);

CREATE TABLE vts_duty_log (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  shift_no INTEGER NOT NULL,
  open_items INTEGER NOT NULL,
  escalations INTEGER NOT NULL
);

CREATE TABLE vts_lounge_visit (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  guest_count INTEGER NOT NULL,
  dwell_min INTEGER NOT NULL,
  paid SMALLINT NOT NULL
);

CREATE TABLE vts_special_assistance (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  service_code VARCHAR(32) NOT NULL,
  escort_min INTEGER NOT NULL,
  wheelchair SMALLINT NOT NULL
);

CREATE TABLE vts_unaccompanied_minor (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  age INTEGER NOT NULL,
  fee BIGINT NOT NULL,
  guardian_pin VARCHAR(32) NOT NULL
);

CREATE TABLE vts_denied_boarding (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  offer_amount BIGINT NOT NULL,
  volunteers INTEGER NOT NULL,
  oversold INTEGER NOT NULL
);

CREATE TABLE vts_meal_voucher (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  value BIGINT NOT NULL,
  delay_band INTEGER NOT NULL,
  issued_day INTEGER NOT NULL
);

CREATE TABLE vts_complaint_case (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  channel VARCHAR(16) NOT NULL,
  age_days INTEGER NOT NULL,
  goodwill BIGINT NOT NULL
);

CREATE TABLE vts_revenue_coupon (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  prorated_amount BIGINT NOT NULL,
  miles INTEGER NOT NULL,
  interline SMALLINT NOT NULL
);

CREATE TABLE vts_commission_statement (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  agency_code VARCHAR(32) NOT NULL,
  rate_percent DECIMAL(12,4) NOT NULL,
  sales BIGINT NOT NULL
);

CREATE TABLE vts_refund_request (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  refund_amount BIGINT NOT NULL,
  penalty BIGINT NOT NULL,
  days_since INTEGER NOT NULL
);

CREATE TABLE vts_currency_rate (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  iso_code VARCHAR(32) NOT NULL,
  rate_value DECIMAL(12,4) NOT NULL,
  effective_day INTEGER NOT NULL
);

CREATE TABLE vts_yield_target (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  load_factor INTEGER NOT NULL,
  floor_fare BIGINT NOT NULL,
  horizon_days INTEGER NOT NULL
);

CREATE TABLE vts_invoice_run (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  line_count INTEGER NOT NULL,
  total_due BIGINT NOT NULL,
  period INTEGER NOT NULL
);

CREATE TABLE vts_cargo_flight (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  flight_no VARCHAR(32) NOT NULL,
  planned_block_min INTEGER NOT NULL,
  fare_class VARCHAR(16) NOT NULL,
  pax_count INTEGER NOT NULL
);

CREATE TABLE vts_cargo_rotation (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  tail_swap_allowed SMALLINT NOT NULL,
  leg_count INTEGER NOT NULL,
  rotation_id VARCHAR(32) NOT NULL
);

CREATE TABLE vts_cargo_aircraft (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  max_takeoff_kg INTEGER NOT NULL,
  tail_number VARCHAR(32) NOT NULL,
  seat_count INTEGER NOT NULL
);

CREATE TABLE vts_cargo_gate_assignment (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  gate_code VARCHAR(32) NOT NULL,
  buffer_min INTEGER NOT NULL
);

CREATE TABLE vts_cargo_delay_event (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  reason_code VARCHAR(32) NOT NULL,
  delay_min INTEGER NOT NULL,
  compensation_due BIGINT NOT NULL
);

CREATE TABLE vts_cargo_slot_request (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  priority INTEGER NOT NULL,
  airport_code VARCHAR(32) NOT NULL
);

CREATE TABLE vts_cargo_crew_pairing (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  layover_hours DECIMAL(12,4) NOT NULL,
  duty_min INTEGER NOT NULL,
  pairing_id VARCHAR(32) NOT NULL
);

CREATE TABLE vts_cargo_crew_member (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  employee_no VARCHAR(32) NOT NULL,
  medical_expiry_day INTEGER NOT NULL,
  seniority INTEGER NOT NULL
);

CREATE TABLE vts_cargo_duty_roster (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  roster_month INTEGER NOT NULL,
  block_hours DECIMAL(12,4) NOT NULL
);

CREATE TABLE vts_cargo_training_record (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  course_code VARCHAR(32) NOT NULL,
  pass_mark INTEGER NOT NULL
);

CREATE TABLE vts_cargo_rest_period (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  rest_min INTEGER NOT NULL,
  home_base VARCHAR(32) NOT NULL,
  minimum_rest_min INTEGER NOT NULL
);

CREATE TABLE vts_cargo_crew_swap (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  bid_points INTEGER NOT NULL,
  swap_fee BIGINT NOT NULL
);

CREATE TABLE vts_cargo_baggage_item (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  tag_number VARCHAR(32) NOT NULL,
  weight_kg DECIMAL(12,4) NOT NULL
);

CREATE TABLE vts_cargo_claim_ticket (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  declared_value BIGINT NOT NULL,
  item_count INTEGER NOT NULL,
  claim_ref VARCHAR(32) NOT NULL
);

CREATE TABLE vts_cargo_container (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  fill_percent INTEGER NOT NULL,
  tare_kg INTEGER NOT NULL,
  uld_code VARCHAR(32) NOT NULL
);

CREATE TABLE vts_cargo_transfer_bag (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  inbound_flight VARCHAR(32) NOT NULL,
  connect_min INTEGER NOT NULL,
  priority INTEGER NOT NULL
);

CREATE TABLE vts_cargo_lost_report (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  description VARCHAR(200) NOT NULL,
  lost_days INTEGER NOT NULL,
  value_claim BIGINT NOT NULL
);

CREATE TABLE vts_cargo_screening_scan (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  scan_ms INTEGER NOT NULL,
  alarm_count INTEGER NOT NULL,
  lane INTEGER NOT NULL
);

CREATE TABLE vts_cargo_turnaround_task (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  task_code VARCHAR(32) NOT NULL,
  target_min INTEGER NOT NULL
);

CREATE TABLE vts_cargo_fuel_order (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  uplift_litres INTEGER NOT NULL,
  truck_id VARCHAR(32) NOT NULL,
  density DECIMAL(12,4) NOT NULL
);

CREATE TABLE vts_cargo_catering_order (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  meal_count INTEGER NOT NULL,
  special_meals INTEGER NOT NULL,
  trolleys INTEGER NOT NULL
);

CREATE TABLE vts_cargo_deicing_job (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  outside_temp_c INTEGER NOT NULL,
  fluid_litres INTEGER NOT NULL,
  holdover_min INTEGER NOT NULL
);

CREATE TABLE vts_cargo_pushback_request (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  towbar_free SMALLINT NOT NULL,
  heading_deg INTEGER NOT NULL
);

CREATE TABLE vts_cargo_ground_vehicle (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  fuel_percent INTEGER NOT NULL,
  vehicle_no VARCHAR(32) NOT NULL
);

CREATE TABLE vts_cargo_frequent_flyer (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  miles_balance INTEGER NOT NULL,
  member_no VARCHAR(32) NOT NULL
);

CREATE TABLE vts_cargo_mileage_accrual (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  cabin VARCHAR(16) NOT NULL,
  flown_miles INTEGER NOT NULL
);

CREATE TABLE vts_cargo_award_redemption (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  surcharge_fee BIGINT NOT NULL,
  partner SMALLINT NOT NULL
);

CREATE TABLE vts_cargo_tier_review (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  segments INTEGER NOT NULL,
  qualifying_spend BIGINT NOT NULL,
  review_day INTEGER NOT NULL
);

CREATE TABLE vts_cargo_partner_credit (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  credit_miles INTEGER NOT NULL,
  partner_code VARCHAR(32) NOT NULL
);

CREATE TABLE vts_cargo_member_benefit (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  benefit_code VARCHAR(32) NOT NULL,
  expiry_day INTEGER NOT NULL
);

CREATE TABLE vts_cargo_booking (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  record_locator VARCHAR(32) NOT NULL,
  passengers INTEGER NOT NULL
);

CREATE TABLE vts_cargo_fare_quote (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  tax_percent INTEGER NOT NULL,
  base_fare BIGINT NOT NULL
);

CREATE TABLE vts_cargo_e_ticket (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  refundable SMALLINT NOT NULL,
  ticket_no VARCHAR(32) NOT NULL,
  coupon_count INTEGER NOT NULL
);

CREATE TABLE vts_cargo_seat_map (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  layout VARCHAR(16) NOT NULL,
  row_count INTEGER NOT NULL
);

CREATE TABLE vts_cargo_ancillary_sale (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  price BIGINT NOT NULL,
  item_code VARCHAR(32) NOT NULL
);

CREATE TABLE vts_cargo_group_contract (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  headcount INTEGER NOT NULL,
  deposit_due BIGINT NOT NULL,
  release_day INTEGER NOT NULL
);

CREATE TABLE vts_cargo_work_package (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  package_no VARCHAR(32) NOT NULL,
  critical SMALLINT NOT NULL,
  man_hours DECIMAL(12,4) NOT NULL
);

CREATE TABLE vts_cargo_defect_report (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  ata_chapter INTEGER NOT NULL,
  recurrence INTEGER NOT NULL
);

CREATE TABLE vts_cargo_component_fit (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  cycle_limit INTEGER NOT NULL,
  part_no VARCHAR(32) NOT NULL
);

CREATE TABLE vts_cargo_engine_run (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  egt_margin DECIMAL(12,4) NOT NULL,
  fuel_flow DECIMAL(12,4) NOT NULL
);

CREATE TABLE vts_cargo_airworthiness_check (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  interval_hours INTEGER NOT NULL,
  check_type VARCHAR(16) NOT NULL,
  overrun_hours INTEGER NOT NULL
);

CREATE TABLE vts_cargo_hangar_slot (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  power_cart SMALLINT NOT NULL,
  dock_hours INTEGER NOT NULL,
  bay_no INTEGER NOT NULL
);

CREATE TABLE vts_cargo_flight_plan (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  route_code VARCHAR(32) NOT NULL,
  trip_fuel_kg INTEGER NOT NULL,
  alternates INTEGER NOT NULL
);

CREATE TABLE vts_cargo_weather_brief (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  crosswind_kt INTEGER NOT NULL,
  station VARCHAR(32) NOT NULL,
  visibility_m INTEGER NOT NULL
);

CREATE TABLE vts_cargo_airspace_notice (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  notice_no VARCHAR(32) NOT NULL,
  active_day INTEGER NOT NULL,
  radius_nm INTEGER NOT NULL
);

CREATE TABLE vts_cargo_diversion_case (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  extra_cost BIGINT NOT NULL,
  extra_minutes INTEGER NOT NULL,
  hotel_beds INTEGER NOT NULL
);

CREATE TABLE vts_cargo_slot_swap (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  mutual SMALLINT NOT NULL,
  given_min INTEGER NOT NULL,
  gained_min INTEGER NOT NULL
);

CREATE TABLE vts_cargo_duty_log (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  escalations INTEGER NOT NULL,
  open_items INTEGER NOT NULL
);

CREATE TABLE vts_cargo_lounge_visit (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  guest_count INTEGER NOT NULL,
  paid SMALLINT NOT NULL,
  dwell_min INTEGER NOT NULL
);

CREATE TABLE vts_cargo_special_assistance (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  service_code VARCHAR(32) NOT NULL,
  escort_min INTEGER NOT NULL,
  wheelchair SMALLINT NOT NULL
);

CREATE TABLE vts_cargo_unaccompanied_minor (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  age INTEGER NOT NULL,
  guardian_pin VARCHAR(32) NOT NULL
);

CREATE TABLE vts_cargo_denied_boarding (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  oversold INTEGER NOT NULL,
  volunteers INTEGER NOT NULL,
  offer_amount BIGINT NOT NULL
);

CREATE TABLE vts_cargo_meal_voucher (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  delay_band INTEGER NOT NULL,
  issued_day INTEGER NOT NULL,
  value BIGINT NOT NULL
);

CREATE TABLE vts_cargo_complaint_case (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  channel VARCHAR(16) NOT NULL,
  age_days INTEGER NOT NULL,
  goodwill BIGINT NOT NULL
);

CREATE TABLE vts_cargo_revenue_coupon (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  miles INTEGER NOT NULL,
  interline SMALLINT NOT NULL,
  prorated_amount BIGINT NOT NULL
);

CREATE TABLE vts_cargo_commission_statement (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  rate_percent DECIMAL(12,4) NOT NULL,
  agency_code VARCHAR(32) NOT NULL
);

CREATE TABLE vts_cargo_refund_request (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  refund_amount BIGINT NOT NULL,
  penalty BIGINT NOT NULL
);

CREATE TABLE vts_cargo_currency_rate (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  effective_day INTEGER NOT NULL,
  iso_code VARCHAR(32) NOT NULL
);

CREATE TABLE vts_cargo_yield_target (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  load_factor INTEGER NOT NULL,
  horizon_days INTEGER NOT NULL,
  floor_fare BIGINT NOT NULL
);

CREATE TABLE vts_cargo_invoice_run (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  period INTEGER NOT NULL,
  line_count INTEGER NOT NULL,
  total_due BIGINT NOT NULL
);

CREATE TABLE vts_charter_flight (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  planned_block_min INTEGER NOT NULL,
  fare_class VARCHAR(16) NOT NULL,
  pax_count INTEGER NOT NULL,
  flight_no VARCHAR(32) NOT NULL
);

CREATE TABLE vts_charter_rotation (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  tail_swap_allowed SMALLINT NOT NULL,
  leg_count INTEGER NOT NULL,
  rotation_id VARCHAR(32) NOT NULL
);

CREATE TABLE vts_charter_aircraft (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  seat_count INTEGER NOT NULL,
  tail_number VARCHAR(32) NOT NULL,
  max_takeoff_kg INTEGER NOT NULL
);

CREATE TABLE vts_charter_gate_assignment (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  buffer_min INTEGER NOT NULL,
  gate_code VARCHAR(32) NOT NULL
);

CREATE TABLE vts_charter_delay_event (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  reason_code VARCHAR(32) NOT NULL,
  delay_min INTEGER NOT NULL,
  compensation_due BIGINT NOT NULL
);

CREATE TABLE vts_charter_slot_request (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  airport_code VARCHAR(32) NOT NULL,
  slot_window_min INTEGER NOT NULL
);

CREATE TABLE vts_charter_crew_pairing (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  layover_hours DECIMAL(12,4) NOT NULL,
  duty_min INTEGER NOT NULL,
  pairing_id VARCHAR(32) NOT NULL
);

CREATE TABLE vts_charter_crew_member (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  employee_no VARCHAR(32) NOT NULL,
  seniority INTEGER NOT NULL,
  medical_expiry_day INTEGER NOT NULL
);

CREATE TABLE vts_charter_duty_roster (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  block_hours DECIMAL(12,4) NOT NULL,
  roster_month INTEGER NOT NULL
);

CREATE TABLE vts_charter_training_record (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  valid_days INTEGER NOT NULL,
  course_code VARCHAR(32) NOT NULL,
  pass_mark INTEGER NOT NULL
);

CREATE TABLE vts_charter_rest_period (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  minimum_rest_min INTEGER NOT NULL,
  home_base VARCHAR(32) NOT NULL,
  rest_min INTEGER NOT NULL
);

CREATE TABLE vts_charter_crew_swap (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  swap_fee BIGINT NOT NULL,
  bid_points INTEGER NOT NULL
);

CREATE TABLE vts_charter_baggage_item (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  weight_kg DECIMAL(12,4) NOT NULL,
  tag_number VARCHAR(32) NOT NULL,
  oversize SMALLINT NOT NULL
);

CREATE TABLE vts_charter_claim_ticket (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  claim_ref VARCHAR(32) NOT NULL,
  declared_value BIGINT NOT NULL
);

CREATE TABLE vts_charter_container (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  uld_code VARCHAR(32) NOT NULL,
  tare_kg INTEGER NOT NULL,
  fill_percent INTEGER NOT NULL
);

CREATE TABLE vts_charter_transfer_bag (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  inbound_flight VARCHAR(32) NOT NULL,
  priority INTEGER NOT NULL,
  connect_min INTEGER NOT NULL
);

CREATE TABLE vts_charter_lost_report (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  value_claim BIGINT NOT NULL,
  lost_days INTEGER NOT NULL
);

CREATE TABLE vts_charter_screening_scan (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  lane INTEGER NOT NULL,
  scan_ms INTEGER NOT NULL
);

CREATE TABLE vts_charter_turnaround_task (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  crew_needed INTEGER NOT NULL,
  target_min INTEGER NOT NULL,
  task_code VARCHAR(32) NOT NULL
);

CREATE TABLE vts_charter_fuel_order (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  truck_id VARCHAR(32) NOT NULL,
  uplift_litres INTEGER NOT NULL
);

CREATE TABLE vts_charter_catering_order (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  meal_count INTEGER NOT NULL,
  trolleys INTEGER NOT NULL,
  special_meals INTEGER NOT NULL
);

CREATE TABLE vts_charter_deicing_job (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  fluid_litres INTEGER NOT NULL,
  holdover_min INTEGER NOT NULL,
  outside_temp_c INTEGER NOT NULL
);

CREATE TABLE vts_charter_pushback_request (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  heading_deg INTEGER NOT NULL,
  towbar_free SMALLINT NOT NULL,
  push_delay_sec INTEGER NOT NULL
);

CREATE TABLE vts_charter_ground_vehicle (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  vehicle_no VARCHAR(32) NOT NULL,
  fuel_percent INTEGER NOT NULL,
  service_hours INTEGER NOT NULL
);

CREATE TABLE vts_charter_frequent_flyer (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  member_no VARCHAR(32) NOT NULL,
  miles_balance INTEGER NOT NULL
);

CREATE TABLE vts_charter_mileage_accrual (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  flown_miles INTEGER NOT NULL,
  bonus_percent INTEGER NOT NULL,
  cabin VARCHAR(16) NOT NULL
);

CREATE TABLE vts_charter_award_redemption (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  partner SMALLINT NOT NULL,
  miles_spent INTEGER NOT NULL
);

CREATE TABLE vts_charter_tier_review (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  review_day INTEGER NOT NULL,
  qualifying_spend BIGINT NOT NULL
);

CREATE TABLE vts_charter_partner_credit (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  fee_rate DECIMAL(12,4) NOT NULL,
  credit_miles INTEGER NOT NULL,
  partner_code VARCHAR(32) NOT NULL
);

CREATE TABLE vts_charter_member_benefit (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  expiry_day INTEGER NOT NULL,
  benefit_code VARCHAR(32) NOT NULL
);

CREATE TABLE vts_charter_booking (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  record_locator VARCHAR(32) NOT NULL,
  passengers INTEGER NOT NULL,
  fare_total BIGINT NOT NULL
);

CREATE TABLE vts_charter_fare_quote (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  tax_percent INTEGER NOT NULL,
  base_fare BIGINT NOT NULL
);

CREATE TABLE vts_charter_e_ticket (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  ticket_no VARCHAR(32) NOT NULL,
  coupon_count INTEGER NOT NULL,
  refundable SMALLINT NOT NULL
);

CREATE TABLE vts_charter_seat_map (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  layout VARCHAR(16) NOT NULL,
  row_count INTEGER NOT NULL,
  blocked_seats INTEGER NOT NULL
);

CREATE TABLE vts_charter_ancillary_sale (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  price BIGINT NOT NULL,
  item_code VARCHAR(32) NOT NULL
);

CREATE TABLE vts_charter_group_contract (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  release_day INTEGER NOT NULL,
  deposit_due BIGINT NOT NULL,
  headcount INTEGER NOT NULL
);

CREATE TABLE vts_charter_work_package (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  man_hours DECIMAL(12,4) NOT NULL,
  critical SMALLINT NOT NULL,
  package_no VARCHAR(32) NOT NULL
);

CREATE TABLE vts_charter_defect_report (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  recurrence INTEGER NOT NULL,
  ata_chapter INTEGER NOT NULL,
  severity INTEGER NOT NULL
);

CREATE TABLE vts_charter_component_fit (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  part_no VARCHAR(32) NOT NULL,
  cycle_limit INTEGER NOT NULL
);

CREATE TABLE vts_charter_engine_run (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  vibration DECIMAL(12,4) NOT NULL,
  egt_margin DECIMAL(12,4) NOT NULL,
  fuel_flow DECIMAL(12,4) NOT NULL
);

CREATE TABLE vts_charter_airworthiness_check (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  check_type VARCHAR(16) NOT NULL,
  interval_hours INTEGER NOT NULL
);

CREATE TABLE vts_charter_hangar_slot (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  bay_no INTEGER NOT NULL,
  power_cart SMALLINT NOT NULL,
  dock_hours INTEGER NOT NULL
);

CREATE TABLE vts_charter_flight_plan (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  alternates INTEGER NOT NULL,
  trip_fuel_kg INTEGER NOT NULL,
  route_code VARCHAR(32) NOT NULL
);

CREATE TABLE vts_charter_weather_brief (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  crosswind_kt INTEGER NOT NULL,
  visibility_m INTEGER NOT NULL,
  station VARCHAR(32) NOT NULL
);

CREATE TABLE vts_charter_airspace_notice (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  notice_no VARCHAR(32) NOT NULL,
  active_day INTEGER NOT NULL
);

CREATE TABLE vts_charter_diversion_case (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  hotel_beds INTEGER NOT NULL,
  extra_cost BIGINT NOT NULL,
  extra_minutes INTEGER NOT NULL
);

CREATE TABLE vts_charter_slot_swap (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  gained_min INTEGER NOT NULL,
  mutual SMALLINT NOT NULL
);

CREATE TABLE vts_charter_duty_log (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  open_items INTEGER NOT NULL,
  shift_no INTEGER NOT NULL,
  escalations INTEGER NOT NULL
);

CREATE TABLE vts_charter_lounge_visit (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  dwell_min INTEGER NOT NULL,
  guest_count INTEGER NOT NULL
);

CREATE TABLE vts_charter_special_assistance (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  service_code VARCHAR(32) NOT NULL,
  wheelchair SMALLINT NOT NULL,
  escort_min INTEGER NOT NULL
);

CREATE TABLE vts_charter_unaccompanied_minor (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  fee BIGINT NOT NULL,
  age INTEGER NOT NULL,
  guardian_pin VARCHAR(32) NOT NULL
);

CREATE TABLE vts_charter_denied_boarding (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  oversold INTEGER NOT NULL,
  offer_amount BIGINT NOT NULL
);

CREATE TABLE vts_charter_meal_voucher (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  issued_day INTEGER NOT NULL,
  value BIGINT NOT NULL
);

CREATE TABLE vts_charter_complaint_case (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  channel VARCHAR(16) NOT NULL,
  age_days INTEGER NOT NULL
);

CREATE TABLE vts_charter_revenue_coupon (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  prorated_amount BIGINT NOT NULL,
  interline SMALLINT NOT NULL,
  miles INTEGER NOT NULL
);

CREATE TABLE vts_charter_commission_statement (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  sales BIGINT NOT NULL,
  agency_code VARCHAR(32) NOT NULL,
  rate_percent DECIMAL(12,4) NOT NULL
);

CREATE TABLE vts_charter_refund_request (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  days_since INTEGER NOT NULL,
  refund_amount BIGINT NOT NULL,
  penalty BIGINT NOT NULL
);

CREATE TABLE vts_charter_currency_rate (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  effective_day INTEGER NOT NULL,
  iso_code VARCHAR(32) NOT NULL,
  rate_value DECIMAL(12,4) NOT NULL
);

CREATE TABLE vts_charter_yield_target (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  floor_fare BIGINT NOT NULL,
  horizon_days INTEGER NOT NULL
);

CREATE TABLE vts_charter_invoice_run (
  id VARCHAR(64) PRIMARY KEY,
  status VARCHAR(24) NOT NULL,
  line_count INTEGER NOT NULL,
  period INTEGER NOT NULL,
  total_due BIGINT NOT NULL
);

