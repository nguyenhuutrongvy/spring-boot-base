INSERT INTO public.customer (id, city, "name")
VALUES (1, 'Austin', 'Alice Carter');
INSERT INTO public.customer (id, city, "name")
VALUES (2, 'Seattle', 'Bob Nguyen');
INSERT INTO public.customer (id, city, "name")
VALUES (3, 'Denver', 'Claire Evans');

INSERT INTO public."policy"
    (id, policy_number, premium, product_type, status, customer_id)
VALUES (1, 'POL-1001', 120.50, 'HEALTH', 'ACTIVE', 1);
INSERT INTO public."policy"
    (id, policy_number, premium, product_type, status, customer_id)
VALUES (2, 'POL-1002', 89.99, 'AUTO', 'ACTIVE', 2);
INSERT INTO public."policy"
    (id, policy_number, premium, product_type, status, customer_id)
VALUES (3, 'POL-1003', 55.25, 'TRAVEL', 'EXPIRED', 3);
INSERT INTO public."policy"
    (id, policy_number, premium, product_type, status, customer_id)
VALUES (4, 'POL-1004', 140.00, 'HEALTH', 'PENDING', 2);

INSERT INTO public.coverage
    (id, "name")
VALUES (1, 'Dental');
INSERT INTO public.coverage
    (id, "name")
VALUES (2, 'Accident');
INSERT INTO public.coverage
    (id, "name")
VALUES (3, 'Vision');
INSERT INTO public.coverage
    (id, "name")
VALUES (4, 'Travel');

INSERT INTO public.policy_coverage
    (policy_id, coverage_id)
VALUES (1, 1);
INSERT INTO public.policy_coverage
    (policy_id, coverage_id)
VALUES (1, 3);
INSERT INTO public.policy_coverage
    (policy_id, coverage_id)
VALUES (2, 2);
INSERT INTO public.policy_coverage
    (policy_id, coverage_id)
VALUES (3, 4);
INSERT INTO public.policy_coverage
    (policy_id, coverage_id)
VALUES (4, 1);
INSERT INTO public.policy_coverage
    (policy_id, coverage_id)
VALUES (4, 2);